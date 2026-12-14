public static BufferedImage getSprite(int x, int y, int width, int height) {
	    BufferedImage sub = spritesheet.getSubimage(x, y, width, height);
	    
	   
	    if (x == 0 && y == 0) {
	        return sub;
	    }
	  
	    return wipePixels(sub);
	}
	private static BufferedImage wipePixels(BufferedImage img) {
		int w = img.getWidth();
		int h = img.getHeight();
		BufferedImage nova = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
		
	
		int backgroundColor = img.getRGB(0, 0); 

		for (int i = 0; i < w; i++) {
			for (int j = 0; j < h; j++) {
				int rgba = img.getRGB(i, j);
				int alpha = (rgba >> 24) & 0xff;
				
			
				if (rgba == backgroundColor || alpha < 255) {
					nova.setRGB(i, j, 0x00000000); 
				} else {
					nova.setRGB(i, j, rgba); 
				}
			}
		}
		return nova;
