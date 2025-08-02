package com.anghan.agrimaster;

import static android.content.Intent.ACTION_VIEW;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.wallet.Wallet;
import com.google.android.gms.wallet.WalletConstants;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.parser.Line;
import com.makeramen.roundedimageview.RoundedImageView;
import com.squareup.picasso.Picasso;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;

public class orderdetails extends AppCompatActivity {
    Model_Order myorder;
    int pageHeight = 1120;
    int pagewidth = 792;
    Bitmap bmp, scaledbmp;
    Model_User myuser;
    Model_Product myproduct;

    private GoogleApiClient mGoogleApiClient;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orderdetails);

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
        TextView txttransactionid=findViewById(R.id.txttransactionid);
        TextView txtpaymenttype=findViewById(R.id.txtpaymenttype);
        TextView lblspayment=findViewById(R.id.lblspayment);
        Button btnrefund=findViewById(R.id.btnrefund);
        Button btnpaytoseller=findViewById(R.id.btnpaytoseller);

        TextView txtsellerid=findViewById(R.id.txtsellerid);
        TextView txtstorename=findViewById(R.id.txtstorename);
        TextView txtsellername=findViewById(R.id.txtsellername);
        TextView txtsellermobile=findViewById(R.id.txtsellermobile);
        TextView txtsellerpaymentamount=findViewById(R.id.txtsellerpaymentamount);


        TextView txttotalamount=findViewById(R.id.txtpaymenttotalprice);
        TextView txtpaymentcommissionprice=findViewById(R.id.txtpaymentcommissionprice);
        TextView txtpaymentbanksettlement=findViewById(R.id.txtpaymentbanksettlement);
        LinearLayout fordeliveredorder=findViewById(R.id.fordeliveredorder);



        Intent intent=getIntent();
        String strorderid=intent.getStringExtra("clickorderid");

        FirebaseDatabase database=FirebaseDatabase.getInstance();

        database.getReference().child("Orders").child(strorderid).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                myorder=snapshot.getValue(Model_Order.class);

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
                        myproduct=snapshot.getValue(Model_Product.class);
                        Picasso.get().load(myproduct.getProductimage().toString()).into(txtprodimg);
                        txtprodtitle.setText(myproduct.getProductname());
                        txtorderqty.setText(myorder.getOrderqty());
                        txtorderprice.setText(myorder.getOrderamount());
                        txtorderid.setText(myorder.getOrderid());
                        txtorderdate.setText(myorder.getDate());
                        String orderamount= myorder.orderamount;
                        String banksettlement=String.valueOf(Integer.parseInt(orderamount)-(Integer.parseInt(orderamount)/10));
                        txtsellerpaymentamount.setText(banksettlement);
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
                                txttransactionid.setText(myorder.getOrdertransactionid());
                                txtpaymenttype.setText(myorder.getPaymenttype());
                                database.getReference().child("Sellers").child(myproduct.getSellerid()).addValueEventListener(new ValueEventListener() {
                                    @Override
                                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                                        Model_registerseller myseller=snapshot.getValue(Model_registerseller.class);
                                        txtsellerid.setText(myproduct.getSellerid());
                                        txtstorename.setText(myseller.getSellerstorename());
                                        txtsellername.setText(myseller.getSellername());
                                        txtsellermobile.setText(myseller.getSellermobilenumber());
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
                        if ((myorder.getStatus().equals("Cancelled")) && myorder.getPaymenttype().equals("Online")){
                            if (myorder.getSellerpaymentstaus().equalsIgnoreCase("paid")){
                                btnrefund.setVisibility(View.INVISIBLE);
                            }
                            else {
                                btnrefund.setVisibility(View.VISIBLE);
                            }
                            lblspayment.setText("Refund Status :");
                            txtsellerpaymentamount.setText(myorder.getOrderamount());


                        }
                        if (myorder.getStatus().equals("Delivered")){
                            btnpaytoseller.setVisibility(View.VISIBLE);
                            fordeliveredorder.setVisibility(View.VISIBLE);
                            txttotalamount.setText(myorder.getOrderamount());
                            txtpaymentcommissionprice.setText(String.valueOf(Integer.parseInt(myorder.getOrderamount())/10));
                            txtpaymentbanksettlement.setText(String.valueOf(Integer.parseInt(myorder.getOrderamount())-(Integer.parseInt(myorder.getOrderamount())/10)));

                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
//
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


                btnrefund.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Intent intent1=new Intent(orderdetails.this,refundorderamount.class);
                        intent1.putExtra("clickorderid",strorderid);
                        startActivity(intent1);
                    }
                });


//                -------------- check payment alredy done --------------------------

                database.getReference().child("Orders").child(myorder.getOrderid()).child("sellerpaymentstaus").addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        String stralreadydone=snapshot.getValue(String.class);
                        if (myorder.getStatus().equalsIgnoreCase("Delivered")) {
                            if ((stralreadydone.equals("Paid"))) {
                                btnpaytoseller.setVisibility(View.INVISIBLE);
                            }
                            else {
                                btnpaytoseller.setVisibility(View.VISIBLE);
                            }
                        }


                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });

//                -----------------------------------

//                ------------------------------------------------- seller payment -------------------------------------------

                btnpaytoseller.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        database.getReference().child("Sellers").child(myorder.getSellerid()).addValueEventListener(new ValueEventListener() {
                            @Override
                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                Model_registerseller myseller=snapshot.getValue(Model_registerseller.class);
                                String orderamount= myorder.orderamount;
                                String finalbanksettlement=String.valueOf(Integer.parseInt(orderamount)-(Integer.parseInt(orderamount)/10));
                                startActivityForResult(createUPIPaymentIntent(myseller.getSellerupiid(), myseller.getSellerstorename(), finalbanksettlement, "order id : "+myorder.getOrderid()), 1);


                            }

                            @Override
                            public void onCancelled(@NonNull DatabaseError error) {

                            }
                        });

                    }
                });


            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });




    }


    private void generateBillPdf(String customerName, List<BillItem> items, double totalAmount) {

        Document document=new Document();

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

    private Intent createUPIPaymentIntent(String upiId, String name, String amount, String note) {
        Intent intent = new Intent();
        intent.setAction(Intent.ACTION_VIEW);
        intent.setData(Uri.parse("upi://pay?pa=" + "7778873540@paytm" + "&pn=" + name + "&am=" + amount + "&cu=INR&tn=" + note));
        Intent chooser = Intent.createChooser(intent, "Pay with...");
        return chooser;
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        FirebaseDatabase database=FirebaseDatabase.getInstance();
        if (requestCode == 1) {
            if (resultCode == RESULT_OK || resultCode == 11) {
                Toast.makeText(this, "Payment successful", Toast.LENGTH_SHORT).show();
                database.getReference().child("Orders").child(myorder.getOrderid()).child("sellerpaymentstaus").setValue("Paid").addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {

                    }
                });
            } else if (resultCode == RESULT_CANCELED) {
                Toast.makeText(this, "Payment cancelled by ADMIN", Toast.LENGTH_SHORT).show();
            } else if (resultCode == RESULT_FIRST_USER) {
                Toast.makeText(this, "Payment failed", Toast.LENGTH_SHORT).show();
            }
        }
    }



}