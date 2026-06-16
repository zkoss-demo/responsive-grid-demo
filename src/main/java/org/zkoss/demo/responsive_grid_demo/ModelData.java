package org.zkoss.demo.responsive_grid_demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ModelData {

	public static List<List<String>> getModelData() {
		return new ArrayList<List<String>>(Arrays.asList(
				new ArrayList<String>(Arrays.asList("NexaCore X1 Router","249.99","Dual-band gigabit router with mesh support and advanced QoS controls","Veltrix Systems","In Stock")),
				new ArrayList<String>(Arrays.asList("PixelForge Pro Monitor","389.50","27-inch 4K UHD display with HDR10 and adjustable ergonomic stand","Lumora Tech","In Stock")),
				new ArrayList<String>(Arrays.asList("QuantumDrive SSD 2TB","179.95","High-speed NVMe solid-state drive with 7000MB/s read performance","Cordyne Storage","Out of Stock")),
				new ArrayList<String>(Arrays.asList("AeroLink Wireless Adapter","42.00","USB-C Wi-Fi 6 adapter delivering stable low-latency connections","Veltrix Systems","In Stock")),
				new ArrayList<String>(Arrays.asList("TitanShield Firewall Appliance","1299.00","Enterprise-grade hardware firewall with intrusion detection","Stratoware","Backordered")),
				new ArrayList<String>(Arrays.asList("EchoMesh Access Point","159.99","Ceiling-mount access point supporting up to 200 concurrent devices","Lumora Tech","In Stock")),
				new ArrayList<String>(Arrays.asList("HyperVault NAS 4-Bay","549.00","Network-attached storage enclosure with RAID and remote backup","Cordyne Storage","In Stock")),
				new ArrayList<String>(Arrays.asList("SwiftPort Docking Station","129.95","12-in-1 USB-C dock with dual 4K output and 100W power delivery","Maridex","Limited Stock")),
				new ArrayList<String>(Arrays.asList("BoltCharge Power Hub","79.99","8-port surge-protected charging station for office workspaces","Maridex","In Stock")),
				new ArrayList<String>(Arrays.asList("SentinelCam Security Module","219.00","PoE network camera with night vision and motion-based alerts","Stratoware","Out of Stock"))
			)
		);
	}
	
}
