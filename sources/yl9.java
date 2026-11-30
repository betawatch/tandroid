// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am9 b;

    public /* synthetic */ yl9(am9 am9Var, byte b) {
        this.a = b;
        this.b = am9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a7, code lost:
    
        if (r1.length() >= r2) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0104, code lost:
    
        if (r0.isRecycled() == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0177, code lost:
    
        r0.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0140, code lost:
    
        if (r0.isRecycled() == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x016b, code lost:
    
        if (r0.isRecycled() == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0175, code lost:
    
        if (r0.isRecycled() == false) goto L93;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        String str = null;
        am9 am9Var = this.b;
        switch (b) {
            case 0:
                String str2 = am9Var.b;
                TLRPC.Document document = am9Var.r;
                if (document != null && !TextUtils.isEmpty(str2)) {
                    try {
                        String str3 = document.mime_type;
                        String lowerCase = str3 == null ? "" : str3.toLowerCase();
                        bitmap = lowerCase.startsWith("image/") ? ho5.G(str2, null, 320.0f, 320.0f, true) : lowerCase.equals("video/mp4") ? eaa.q(1, str2) : null;
                        if (bitmap != null) {
                            try {
                                ArrayList<TLRPC.DocumentAttribute> arrayList = document.attributes;
                                int size = arrayList.size();
                                int i = 0;
                                while (true) {
                                    if (i < size) {
                                        TLRPC.DocumentAttribute documentAttribute = arrayList.get(i);
                                        i++;
                                        if (documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) {
                                        }
                                    } else {
                                        TLRPC.TL_documentAttributeImageSize tL_documentAttributeImageSize = new TLRPC.TL_documentAttributeImageSize();
                                        tL_documentAttributeImageSize.w = bitmap.getWidth();
                                        tL_documentAttributeImageSize.h = bitmap.getHeight();
                                        document.attributes.add(tL_documentAttributeImageSize);
                                    }
                                }
                                TLRPC.PhotoSize U = ho5.U(bitmap, 320.0f, 320.0f, 80, false);
                                if (U != null) {
                                    document.thumbs.clear();
                                    document.thumbs.add(U);
                                    document.flags |= 1;
                                    tc4.H(am9Var.a);
                                    File K = tc4.K(U, null, true, true);
                                    if (K != null && K.exists()) {
                                        str = K.getAbsolutePath();
                                    }
                                    break;
                                } else {
                                    break;
                                }
                            } catch (Throwable unused) {
                                if (bitmap != null) {
                                    break;
                                }
                                am9Var.G = str;
                                gl.d3(new yl9(am9Var, (byte) 2));
                                return;
                            }
                        } else if (bitmap != null) {
                            break;
                        }
                    } catch (Throwable unused2) {
                        bitmap = null;
                    }
                }
                am9Var.G = str;
                gl.d3(new yl9(am9Var, (byte) 2));
                return;
            case 1:
                String str4 = am9Var.b;
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(str4, options);
                    String str5 = options.outMimeType;
                    boolean z = str5 != null && (str5.equalsIgnoreCase("image/jpeg") || str5.equalsIgnoreCase("image/jpg"));
                    float Z0 = gl.Z0(false);
                    Bitmap G = ho5.G(str4, null, Z0, Z0, true);
                    if (G == null) {
                        G = ho5.G(str4, null, 800.0f, 800.0f, true);
                    }
                    if (G != null) {
                        File file = new File(tc4.A(4), "rich_jpeg_" + Math.abs(str4.hashCode()) + ".jpg");
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                boolean compress = G.compress(Bitmap.CompressFormat.JPEG, 89, fileOutputStream);
                                fileOutputStream.close();
                                if (compress && file.length() > 0) {
                                    if (z) {
                                        long length = new File(str4).length();
                                        if (length > 0) {
                                            break;
                                        }
                                    }
                                    str4 = file.getAbsolutePath();
                                }
                            } finally {
                            }
                        } finally {
                            G.recycle();
                        }
                    }
                } catch (Throwable unused3) {
                }
                gl.d3(new v19(am9Var, str4, (byte) 28));
                return;
            default:
                if (am9Var.x || am9Var.y) {
                    return;
                }
                am9Var.a(am9Var.b);
                return;
        }
    }
}
