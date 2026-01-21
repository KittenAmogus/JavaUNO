package com.kittenamogus.javauno.bluetooth;

import java.io.*;
import javax.bluetooth.*;
import javax.microedition.io.*;


public class Bluetooth {
	private InputStream is;
	private OutputStream os;

	private StreamConnectionNotifier notifier;
	private StreamConnection conn;

	// Random generate with (Python3.14).uuid.uuid4()
	private static final String UUID = "cbb68e3a-87c6-4702-89b6-39817ce60849";

	public Bluetooth() throws IOException {
		LocalDevice local = LocalDevice.getLocalDevice();
		local.setDiscoverable( DiscoveryAgent.GIAC );

		String url = "btspp://localhost:" + UUID + ";name=JavaUnoServer;authorize=false";

		notifier = (StreamConnectionNotifier) Connector.open( url );

		conn = notifier.acceptAndOpen();

		is = conn.openInputStream();
		os = conn.openOutputStream();

		os.write( 0xFF );
		os.flush();
	}
}

