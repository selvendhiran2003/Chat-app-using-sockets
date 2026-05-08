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

public class Server extends Frame implements ActionListener, Runnable{
	
	TextField textField;
	TextArea textArea;
	Button send;
	
	ServerSocket serverSocket;
	Socket socket;
	DataInputStream dataInputStream;
	DataOutputStream dataOutputStream;
	
	Thread chat ;
	Server() throws IOException{
		
		textField = new TextField();
		textArea = new TextArea();
		send = new Button("Send");
		
		send.addActionListener(this);
		
		serverSocket = new ServerSocket(1000);
		socket = serverSocket.accept();
		
		dataInputStream = new DataInputStream(socket.getInputStream());
		dataOutputStream = new DataOutputStream(socket.getOutputStream());
		
		add(textField);
		add(textArea);
		add(send);
		
		chat = new Thread(this);
		chat.setDaemon(true);
		chat.start();
		
		setSize(500,500);
		setTitle("Server");
		setLayout(new FlowLayout());
		setVisible(true);
		
	}

	

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		String msg = textField.getText();
		textArea.append("Server: "+msg);
		textField.setText("");
		
		try {
			dataOutputStream.writeUTF(msg);
			dataOutputStream.flush();
		} catch (IOException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
	}


	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}



	@Override
	public void run() {
		while(true) {
			try {
				String msg = dataInputStream.readUTF();
				textArea.append("Gomi: "+msg);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
	}
	}

}
