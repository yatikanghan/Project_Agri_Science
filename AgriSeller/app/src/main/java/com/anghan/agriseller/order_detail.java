package com.anghan.agriseller;

import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
import static android.graphics.Color.BLACK;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.pdf.PdfDocument;
import android.media.Image;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import android.print.PrintManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.Header;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.squareup.picasso.Picasso;

import org.w3c.dom.Text;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class order_detail extends AppCompatActivity {
    int pageHeight = 1120;
    int pagewidth = 792;
    Bitmap bmp, scaledbmp;
    Model_Order myorder;
    Model_User myuser;
    private static final int PERMISSION_REQUEST_CODE = 200;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_detail);
        getSupportActionBar().hide();
        ImageView backbtn=findViewById(R.id.backbtn);
        backbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        bmp = BitmapFactory.decodeResource(getResources(), R.drawable.agriscience_black_icon);
        scaledbmp = Bitmap.createScaledBitmap(bmp, 140, 140, false);

        LinearLayout forpending=findViewById(R.id.forpending);
        LinearLayout forintransist=findViewById(R.id.forintransist);
        LinearLayout fordelivered=findViewById(R.id.fordeliveredorder);

        ImageView txtprodimg=findViewById(R.id.txtprodimage);
        TextView txtprodtitle=findViewById(R.id.txtprodtitle);
        TextView txtorderqty=findViewById(R.id.txtorderqty);
        TextView txtorderprice=findViewById(R.id.txttotalprice);
        TextView txtorderid=findViewById(R.id.txtorderid);
        TextView txtorderdate=findViewById(R.id.txtorderdate);
        TextView txtcname=findViewById(R.id.txtcname);
        TextView txtcemail=findViewById(R.id.txtcemail);
        TextView txtcmobile=findViewById(R.id.txtcmobile);
        TextView txtorderaddress=findViewById(R.id.txtorderaddress);
        TextView txtcity=findViewById(R.id.txtordercity);
        TextView txtstate=findViewById(R.id.txtorderstate);
        TextView txtpincode=findViewById(R.id.txtorderpin);
        TextView txtstatus=findViewById(R.id.txtorderstatus);
        TextView txtsellerpayment=findViewById(R.id.txtsellerpayment);
        TextView err_trackingid=findViewById(R.id.err_trackingid);
        EditText txttrackingid=findViewById(R.id.txttrackingid);
        CardView btnshipnow=findViewById(R.id.btnshipnow);
        CardView btndelivered=findViewById(R.id.btndelivered);

        TextView txttotalamount=findViewById(R.id.txtpaymenttotalprice);
        TextView txtpaymentcommissionprice=findViewById(R.id.txtpaymentcommissionprice);
        TextView txtpaymentbanksettlement=findViewById(R.id.txtpaymentbanksettlement);


        Intent intent=getIntent();
        String strorderid=intent.getStringExtra("clickorderid");
        FirebaseDatabase database=FirebaseDatabase.getInstance();

        database.getReference().child("Orders").child(strorderid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                myorder=snapshot.getValue(Model_Order.class);

                if (myorder.getStatus().equals("Pending")){
                    forpending.setVisibility(View.VISIBLE);

                }else if(myorder.getStatus().equals("In Transist")){
                    forintransist.setVisibility(View.VISIBLE);

                }else if (myorder.getStatus().equals("Delivered")){

                    fordelivered.setVisibility(View.VISIBLE);
                    txttotalamount.setText(myorder.getOrderamount());
                    txtpaymentcommissionprice.setText(String.valueOf(Integer.parseInt(myorder.getOrderamount())/10));
                    txtpaymentbanksettlement.setText(String.valueOf(Integer.parseInt(myorder.getOrderamount())-(Integer.parseInt(myorder.getOrderamount())/10)));


                }else if (myorder.getStatus().equals("Cancelled")){

                }else {

                }

                database.getReference().child("Users").child(myorder.getUserid()).addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        myuser=snapshot.getValue(Model_User.class);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });

                database.getReference().child("Products").child(myorder.getProductid()).addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        Model_Product myproduct=snapshot.getValue(Model_Product.class);
                        Picasso.get().load(myproduct.getProductimage().toString()).into(txtprodimg);
                        txtprodtitle.setText(myproduct.getProductname());
                        txtorderqty.setText(myorder.getOrderqty());
                        txtorderprice.setText(myorder.getOrderamount());
                        txtorderid.setText(myorder.getOrderid());
                        txtorderdate.setText(myorder.getDate());
                        database.getReference().child("Users").child(myorder.getUserid()).addValueEventListener(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                            Model_User myuser=snapshot.getValue(Model_User.class);
                            txtcname.setText(myuser.getStruname());
                            txtcemail.setText(myuser.getStrusername());
                            txtcmobile.setText(myuser.getStrumobile());
                            txtorderaddress.setText(myorder.getAddressline1() + "\n"+myorder.getAddressline2()+"\n"+myorder.getCity()+", "+myorder.getState()+"-"+myorder.getPincode());
                            txtcity.setText(myorder.getCity());
                            txtstate.setText(myorder.getState());
                            txtpincode.setText(myorder.getPincode());
                            txtstatus.setText(myorder.getStatus());
                            txtsellerpayment.setText(myorder.getSellerpaymentstaus());

                            }

                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {

                            }
                        });

//        --------------------------------------------------------- invoice ----------------------------------

                        Button btnprintinvoice=findViewById(R.id.btnprintinvoice);
                        btnprintinvoice.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
//                                if (checkPermission()){

                                    List<BillItem> billItems=new ArrayList<>();
                                    billItems.add(new BillItem(myproduct.getProductname(),myorder.getOrderqty(),myproduct.getSellingprice()));
                                    generateBillPdf("Customer Name", billItems,Double.parseDouble(myorder.getOrderamount()));
//                                }else {
//                                    Toast.makeText(order_detail.this, "Something Wrong", Toast.LENGTH_SHORT).show();
//                                }

                            }
                        });



//        --------------------------------------------------------- invoice ----------------------------------

                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });




        btnshipnow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String strtrackingid=txttrackingid.getText().toString();
                if (strtrackingid.length()==15){
                    err_trackingid.setVisibility(View.INVISIBLE);
                    myorder.setTrackingid(strtrackingid);
                    myorder.setStatus("In Transist");
                    database.getReference().child("Orders").child(strorderid).setValue(myorder).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if (task.isSuccessful()){
                                finish();
                            }
                        }
                    });
                }
                else {
                    err_trackingid.setVisibility(View.VISIBLE);
                }
            }
        });
        AlertDialog.Builder builder=new AlertDialog.Builder(this);
        btndelivered.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                builder.setTitle("Delivered!!!");
                builder.setMessage("Are you sure??");
                builder.setIcon(R.drawable.delivered_icon);
                builder.setCancelable(false);
                builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        myorder.setStatus("Delivered");
                        database.getReference().child("Orders").child(strorderid).setValue(myorder).addOnCompleteListener(new OnCompleteListener<Void>() {
                            @Override
                            public void onComplete(@NonNull Task<Void> task) {
                                if (task.isSuccessful()){
                                    finish();
                                }
                            }
                        });
                    }
                });
                builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                AlertDialog cdialog=builder.create();
                cdialog.setTitle("Delivered!!!");
                cdialog.show();
            }
        });

        





    }

    private void generateBillPdf(String customerName, List<BillItem> items, double totalAmount) {

        Document document = new Document();
        Date date=new Date();
        try {
            // Create a new file in the Downloads directory
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "bill"+date.getTime()+".pdf");
            FileOutputStream outputStream = new FileOutputStream(file);

            // Create a new PdfWriter object to write to the file
            PdfWriter.getInstance(document, outputStream);

            // Open the document
            document.open();


            // Create a new PdfPTable object to hold the bill data
            PdfPTable table = new PdfPTable(4);
            PdfPTable table1 = new PdfPTable(1);

            // Create a new PdfPCell object to hold the bill layout
            PdfPCell cell1 = new PdfPCell();
            Paragraph myhead=new Paragraph("Agri Science");
            Font font=new Font();
            font.setColor(63,44,133);
            myhead.setFont(font);
            font.setSize(30f);
            font.setStyle(Font.BOLD);
            font.setFamily(Font.FontFamily.TIMES_ROMAN.toString());
            cell1.addElement(myhead);
            cell1.setFixedHeight(70f);
            cell1.setBorder(0);
            cell1.setVerticalAlignment(1);
            cell1.setHorizontalAlignment(1);
            table1.addCell(cell1);

            PdfPCell invoice = new PdfPCell();
            Paragraph myheadinvoice=new Paragraph(" ORDER INVOICE ");
            Font font1=new Font();
            font.setColor(200,0,0);
            myheadinvoice.setFont(font1);
            font.setSize(30f);
            invoice.addElement(myheadinvoice);
            invoice.setFixedHeight(40f);
            invoice.setBorder(0);
            invoice.setVerticalAlignment(1);
            invoice.setHorizontalAlignment(1);
            table1.addCell(invoice);






            document.add(table1);

            PdfPTable tablecust = new PdfPTable(2);
            tablecust.addCell(new Paragraph("Customer Name : "));
            tablecust.addCell(new Paragraph(myuser.getStruname()));
            tablecust.addCell(new Paragraph("Email ID : "));
            tablecust.addCell(new Paragraph(myuser.getStrusername()));
            tablecust.addCell(new Paragraph("Mobile No. : "));
            tablecust.addCell(new Paragraph(myuser.getStrumobile()));
            tablecust.addCell(new Paragraph("Address. : \n"));
            tablecust.addCell(new Paragraph(myorder.getAddressline1()+", "+myorder.getAddressline2()+"\n"+myorder.getCity()+", "+myorder.getState()+" - "+myorder.getPincode()+"."));
            tablecust.addCell(new Paragraph("Order Date : "));
            tablecust.addCell(new Paragraph(myorder.getDate()));
            tablecust.addCell(new Paragraph("Order id : "));
            tablecust.addCell(new Paragraph(myorder.getOrderid()));
            document.add(tablecust);

            table.setPaddingTop(40f);

            PdfPCell blankcell=new PdfPCell(new Paragraph("      "));
            blankcell.setBorder(0);
            blankcell.setPaddingTop(30f);
            table.addCell(blankcell);
            table.addCell(blankcell);
            table.addCell(blankcell);
            table.addCell(blankcell);

            table.addCell(new Paragraph("\nItem Name\n "));
            table.addCell(new Paragraph("\nQuantity\n "));
            table.addCell(new Paragraph("\nPrice\n "));
            table.addCell(new Paragraph("\nTotal\n "));

            table.addCell(new Paragraph("\n"+items.get(0).getName()+"\n "));
            table.addCell(new Paragraph("\n"+items.get(0).getQuantity()+"\n "));
            table.addCell(new Paragraph("\n"+items.get(0).getPrice()+"\n "));
            table.addCell(new Paragraph("\n"+String.valueOf(totalAmount)+"\n "));


            // Add the table to the document
            document.add(table);

            // Close the document
            document.close();

            // Notify the user that the file has been downloaded
            Toast.makeText(this, "Bill Download Successful", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (DocumentException e) {
            e.printStackTrace();
        }
    }


}




