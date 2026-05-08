package com.chat;

import java.awt.Button;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.TextArea;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Client extends Frame implements ActionListener, Runnable{
	
	TextField textField;
	TextArea textArea;
	Button send;
	
	
	Socket socket;
	DataInputStream dataInputStream;
	DataOutputStream dataOutputStream;
	
	Thread chat ;
	Client() throws IOException{
		
		textField = new TextField();
		textArea = new TextArea();
		send = new Button("Send");
		
		send.addActionListener(this);
		
		socket = new Socket("localhost",1000);
		
		dataInputStream = new DataInputStream(socket.getInputStream());
		dataOutputStream = new DataOutputStream(socket.getOutputStream());
		
		add(textField);
		add(textArea);
		add(send);
		
		chat = new Thread(this);
		chat.setDaemon(true);
		chat.start();
		
		setSize(500,500);
		setTitle("Client");
		setLayout(new FlowLayout());
		setVisible(true);
		
	}

	

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String msg = textField.getText();
		textArea.append("Client: "+msg);
		textField.setText("");
		
		try {
			dataOutputStream.writeUTF(msg);
			dataOutputStream.flush();
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}


	
	
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		new Client();
	}



	@Override
	public void run() {
		while(true) {
			try {
				String msg = dataInputStream.readUTF();
				textArea.append("Client: "+msg);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
	}
	}

}



