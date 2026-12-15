// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xea implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ kv7 f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xea(nga ngaVar, int i, TLRPC.Message message, int i2, int i3, TLRPC.Message message2, xa7 xa7Var, int i4) {
        this.a = (byte) 0;
        this.f = ngaVar;
        this.b = i;
        this.h = message;
        this.d = i2;
        this.e = i3;
        this.n = message2;
        this.r = xa7Var;
        this.c = i4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x0302, code lost:
    
        r9.recycle();
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0300, code lost:
    
        if (r9.isRecycled() != false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02f4, code lost:
    
        if (r9.isRecycled() == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0305, code lost:
    
        r5 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0219 A[LOOP:1: B:53:0x0217->B:54:0x0219, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01f7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        File file;
        boolean z;
        File file2;
        final File file3;
        whb whbVar;
        final File file4;
        final File file5;
        ha7 j0;
        ImageReceiver imageReceiver;
        File file6;
        File file7;
        boolean z2;
        File file8;
        File file9;
        File file10;
        boolean z3;
        final File file11;
        final File file12;
        final File file13;
        final File file14;
        final File file15;
        int size;
        int i;
        ha7 j02;
        ImageReceiver imageReceiver2;
        byte b = this.a;
        boolean z4 = this.d;
        Object obj = this.r;
        Object obj2 = this.n;
        int i2 = this.c;
        int i3 = this.b;
        Object obj3 = this.h;
        kv7 kv7Var = this.f;
        final byte b2 = 0;
        switch (b) {
            case 0:
                nga ngaVar = (nga) kv7Var;
                TLRPC.Message message = (TLRPC.Message) obj3;
                TLRPC.Message message2 = (TLRPC.Message) obj2;
                xa7 xa7Var = (xa7) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(i3));
                ij7 messagesController = ngaVar.getMessagesController();
                long j = message.dialog_id;
                boolean z5 = this.e;
                messagesController.Z(arrayList, null, null, j, false, this.d ? 1 : 0, false, 0L, null, 0, z5, message2.id);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new xa7(xa7Var.K1, xa7Var.k, true, true));
                ngaVar.getMessagesController().A5(z5 ? 1 : 0, message.dialog_id, arrayList2);
                ngaVar.getMediaDataController().x0(message.dialog_id);
                ngaVar.c0(i3);
                ngaVar.h0(i3, i2 != 0);
                return;
            case 1:
                nlb nlbVar = (nlb) kv7Var;
                rkb rkbVar = (rkb) obj3;
                whb whbVar2 = (whb) obj2;
                final wjb wjbVar = (wjb) obj;
                int i4 = nlbVar.c;
                ArrayList arrayList3 = new ArrayList();
                rkbVar.k0(arrayList3, false, false, false, false, whbVar2);
                if (!whbVar2.K) {
                    whbVar2.S0 = Utilities.k(rkbVar.getLcm(), 7500L, 5000L);
                }
                List<TLRPC.InputDocument> masks = rkbVar.getMasks();
                final ArrayList arrayList4 = masks != null ? new ArrayList(masks) : null;
                boolean z6 = whbVar2.K;
                boolean D = whbVar2.D();
                arrayList3.clear();
                Bitmap k0 = rkbVar.k0(arrayList3, true, false, false, !z6, whbVar2);
                ArrayList arrayList5 = arrayList3.isEmpty() ? null : arrayList3;
                uf4.H(i4);
                final File L = uf4.L(pt5.W(k0, Bitmap.CompressFormat.PNG, whbVar2.i0, whbVar2.j0, 87), null, true, true);
                if (k0 != null && !k0.isRecycled()) {
                    k0.recycle();
                }
                if (whbVar2.u) {
                    long j2 = whbVar2.z0;
                    if (j2 != Long.MIN_VALUE) {
                        Drawable drawable = whbVar2.x0;
                        if (drawable == null) {
                            drawable = gv8.d(null, i4, j2, nlbVar.d2);
                        }
                        if (drawable != null) {
                            File w = whb.w(i4, "webp");
                            Bitmap createBitmap = Bitmap.createBitmap(i3, i2, Bitmap.Config.ARGB_8888);
                            whb.j(new Canvas(createBitmap), drawable, createBitmap.getWidth(), createBitmap.getHeight());
                            try {
                                try {
                                    createBitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(w));
                                    break;
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                    break;
                                }
                            } catch (Throwable th) {
                                if (!createBitmap.isRecycled()) {
                                    createBitmap.recycle();
                                }
                                throw th;
                            }
                        } else {
                            file7 = null;
                        }
                        file = file7;
                        if (whbVar2.u && whbVar2.K) {
                            int i5 = whbVar2.k0;
                            int i6 = whbVar2.l0;
                            j0 = rkbVar.j0();
                            if (j0 != null) {
                                ba7 ba7Var = j0.t0;
                                if (ba7Var.getChildCount() == 1 && i5 > 0 && i6 > 0 && (ba7Var.getChildAt(0) instanceof yd2)) {
                                    imageReceiver = ((yd2) ba7Var.getChildAt(0)).getPhotoImage();
                                    if (imageReceiver != null) {
                                        float f = imageReceiver.N0;
                                        if (((int) f) > 0) {
                                            float f2 = imageReceiver.O0;
                                            if (((int) f2) > 0) {
                                                float f3 = i5;
                                                float f4 = i6;
                                                float max = Math.max(f / f3, f2 / f4);
                                                int i7 = (int) ((f3 * max) / 2.0f);
                                                int i8 = (int) ((f4 * max) / 2.0f);
                                                Bitmap createBitmap2 = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
                                                float[] fArr = new float[8];
                                                int i9 = 0;
                                                while (true) {
                                                    int[] iArr = imageReceiver.X0;
                                                    z = D;
                                                    if (i9 >= iArr.length) {
                                                        Canvas canvas = new Canvas(createBitmap2);
                                                        Path path = new Path();
                                                        canvas.scale(0.5f, 0.5f);
                                                        RectF rectF = bm.P;
                                                        float f5 = (i7 * 2.0f) / 2.0f;
                                                        float f6 = imageReceiver.N0 / 2.0f;
                                                        float f7 = (i8 * 2.0f) / 2.0f;
                                                        float f8 = imageReceiver.O0 / 2.0f;
                                                        file2 = file;
                                                        rectF.set(f5 - f6, f7 - f8, f6 + f5, f8 + f7);
                                                        path.addRoundRect(rectF, fArr, Path.Direction.CW);
                                                        Paint paint = new Paint(1);
                                                        paint.setColor(-1);
                                                        canvas.drawPath(path, paint);
                                                        try {
                                                            file6 = whb.w(i4, "webp");
                                                            createBitmap2.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(file6));
                                                        } catch (Exception e2) {
                                                            zf4.g(e2, true);
                                                            file6 = null;
                                                        }
                                                        createBitmap2.recycle();
                                                        file3 = file6;
                                                        if (z) {
                                                            whbVar = whbVar2;
                                                            file4 = null;
                                                        } else {
                                                            whbVar = whbVar2;
                                                            Bitmap k02 = rkbVar.k0(new ArrayList(), false, true, false, false, whbVar);
                                                            uf4.H(i4);
                                                            File L2 = uf4.L(pt5.W(k02, Bitmap.CompressFormat.PNG, i3, i2, 87), null, true, true);
                                                            if (k02 != null && !k02.isRecycled()) {
                                                                k02.recycle();
                                                            }
                                                            file4 = L2;
                                                        }
                                                        if (z4) {
                                                            Bitmap blurBitmap = rkbVar.getBlurBitmap();
                                                            uf4.H(i4);
                                                            File L3 = uf4.L(pt5.W(blurBitmap, Bitmap.CompressFormat.PNG, i3, i2, 87), null, true, true);
                                                            if (blurBitmap != null && !blurBitmap.isRecycled()) {
                                                                blurBitmap.recycle();
                                                            }
                                                            file5 = L3;
                                                        } else {
                                                            file5 = null;
                                                        }
                                                        final byte b3 = 0;
                                                        final boolean z7 = this.e;
                                                        final ArrayList arrayList6 = arrayList5;
                                                        final whb whbVar3 = whbVar;
                                                        final File file16 = file2;
                                                        bm.f3(new Runnable() { // from class: zjb
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b4 = b3;
                                                                Runnable runnable = wjbVar;
                                                                ArrayList arrayList7 = arrayList4;
                                                                File file17 = file5;
                                                                File file18 = file3;
                                                                File file19 = file4;
                                                                File file20 = file16;
                                                                File file21 = L;
                                                                ArrayList arrayList8 = arrayList6;
                                                                boolean z8 = z7;
                                                                whb whbVar4 = whbVar3;
                                                                switch (b4) {
                                                                    case 0:
                                                                        wjb wjbVar2 = (wjb) runnable;
                                                                        try {
                                                                            File file22 = whbVar4.P0;
                                                                            if (file22 != null) {
                                                                                file22.delete();
                                                                            }
                                                                        } catch (Exception unused) {
                                                                        }
                                                                        try {
                                                                            File file23 = whbVar4.R0;
                                                                            if (file23 != null) {
                                                                                file23.delete();
                                                                            }
                                                                        } catch (Exception unused2) {
                                                                        }
                                                                        try {
                                                                            File file24 = whbVar4.Q0;
                                                                            if (file24 != null) {
                                                                                file24.delete();
                                                                            }
                                                                        } catch (Exception unused3) {
                                                                        }
                                                                        whbVar4.P0 = null;
                                                                        whbVar4.R0 = null;
                                                                        whbVar4.Q0 = null;
                                                                        File file25 = whbVar4.Y0;
                                                                        if (file25 != null) {
                                                                            try {
                                                                                file25.delete();
                                                                            } catch (Exception e3) {
                                                                                zf4.g(e3, true);
                                                                            }
                                                                            whbVar4.Y0 = null;
                                                                        }
                                                                        File file26 = whbVar4.X0;
                                                                        if (file26 != null) {
                                                                            try {
                                                                                file26.delete();
                                                                            } catch (Exception e4) {
                                                                                zf4.g(e4, true);
                                                                            }
                                                                            whbVar4.X0 = null;
                                                                        }
                                                                        whbVar4.j |= z8;
                                                                        whbVar4.T0 = arrayList8;
                                                                        whbVar4.P0 = file21;
                                                                        whbVar4.Y0 = file20;
                                                                        whbVar4.R0 = file19;
                                                                        whbVar4.X0 = file18;
                                                                        whbVar4.Q0 = file17;
                                                                        whbVar4.U0 = arrayList7;
                                                                        wjbVar2.run();
                                                                        break;
                                                                    default:
                                                                        gi7 gi7Var = (gi7) runnable;
                                                                        try {
                                                                            File file27 = whbVar4.P0;
                                                                            if (file27 != null) {
                                                                                file27.delete();
                                                                            }
                                                                        } catch (Exception unused4) {
                                                                        }
                                                                        try {
                                                                            File file28 = whbVar4.R0;
                                                                            if (file28 != null) {
                                                                                file28.delete();
                                                                            }
                                                                        } catch (Exception unused5) {
                                                                        }
                                                                        try {
                                                                            File file29 = whbVar4.Q0;
                                                                            if (file29 != null) {
                                                                                file29.delete();
                                                                            }
                                                                        } catch (Exception unused6) {
                                                                        }
                                                                        whbVar4.P0 = null;
                                                                        whbVar4.R0 = null;
                                                                        whbVar4.Q0 = null;
                                                                        File file30 = whbVar4.Y0;
                                                                        if (file30 != null) {
                                                                            try {
                                                                                file30.delete();
                                                                            } catch (Exception e5) {
                                                                                zf4.g(e5, true);
                                                                            }
                                                                            whbVar4.Y0 = null;
                                                                        }
                                                                        File file31 = whbVar4.X0;
                                                                        if (file31 != null) {
                                                                            try {
                                                                                file31.delete();
                                                                            } catch (Exception e6) {
                                                                                zf4.g(e6, true);
                                                                            }
                                                                            whbVar4.X0 = null;
                                                                        }
                                                                        whbVar4.j |= z8;
                                                                        whbVar4.T0 = arrayList8;
                                                                        whbVar4.P0 = file21;
                                                                        whbVar4.Y0 = file20;
                                                                        whbVar4.R0 = file19;
                                                                        whbVar4.X0 = file18;
                                                                        whbVar4.Q0 = file17;
                                                                        whbVar4.U0 = arrayList7;
                                                                        gi7Var.run();
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        return;
                                                    }
                                                    int i10 = i9 << 1;
                                                    float f9 = iArr[i9];
                                                    fArr[i10] = f9;
                                                    fArr[i10 + 1] = f9;
                                                    i9++;
                                                    D = z;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            imageReceiver = null;
                            if (imageReceiver != null) {
                            }
                        }
                        z = D;
                        file2 = file;
                        file3 = null;
                        if (z) {
                        }
                        if (z4) {
                        }
                        final byte b32 = 0;
                        final boolean z72 = this.e;
                        final ArrayList arrayList62 = arrayList5;
                        final whb whbVar32 = whbVar;
                        final File file162 = file2;
                        bm.f3(new Runnable() { // from class: zjb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b4 = b32;
                                Runnable runnable = wjbVar;
                                ArrayList arrayList7 = arrayList4;
                                File file17 = file5;
                                File file18 = file3;
                                File file19 = file4;
                                File file20 = file162;
                                File file21 = L;
                                ArrayList arrayList8 = arrayList62;
                                boolean z8 = z72;
                                whb whbVar4 = whbVar32;
                                switch (b4) {
                                    case 0:
                                        wjb wjbVar2 = (wjb) runnable;
                                        try {
                                            File file22 = whbVar4.P0;
                                            if (file22 != null) {
                                                file22.delete();
                                            }
                                        } catch (Exception unused) {
                                        }
                                        try {
                                            File file23 = whbVar4.R0;
                                            if (file23 != null) {
                                                file23.delete();
                                            }
                                        } catch (Exception unused2) {
                                        }
                                        try {
                                            File file24 = whbVar4.Q0;
                                            if (file24 != null) {
                                                file24.delete();
                                            }
                                        } catch (Exception unused3) {
                                        }
                                        whbVar4.P0 = null;
                                        whbVar4.R0 = null;
                                        whbVar4.Q0 = null;
                                        File file25 = whbVar4.Y0;
                                        if (file25 != null) {
                                            try {
                                                file25.delete();
                                            } catch (Exception e3) {
                                                zf4.g(e3, true);
                                            }
                                            whbVar4.Y0 = null;
                                        }
                                        File file26 = whbVar4.X0;
                                        if (file26 != null) {
                                            try {
                                                file26.delete();
                                            } catch (Exception e4) {
                                                zf4.g(e4, true);
                                            }
                                            whbVar4.X0 = null;
                                        }
                                        whbVar4.j |= z8;
                                        whbVar4.T0 = arrayList8;
                                        whbVar4.P0 = file21;
                                        whbVar4.Y0 = file20;
                                        whbVar4.R0 = file19;
                                        whbVar4.X0 = file18;
                                        whbVar4.Q0 = file17;
                                        whbVar4.U0 = arrayList7;
                                        wjbVar2.run();
                                        break;
                                    default:
                                        gi7 gi7Var = (gi7) runnable;
                                        try {
                                            File file27 = whbVar4.P0;
                                            if (file27 != null) {
                                                file27.delete();
                                            }
                                        } catch (Exception unused4) {
                                        }
                                        try {
                                            File file28 = whbVar4.R0;
                                            if (file28 != null) {
                                                file28.delete();
                                            }
                                        } catch (Exception unused5) {
                                        }
                                        try {
                                            File file29 = whbVar4.Q0;
                                            if (file29 != null) {
                                                file29.delete();
                                            }
                                        } catch (Exception unused6) {
                                        }
                                        whbVar4.P0 = null;
                                        whbVar4.R0 = null;
                                        whbVar4.Q0 = null;
                                        File file30 = whbVar4.Y0;
                                        if (file30 != null) {
                                            try {
                                                file30.delete();
                                            } catch (Exception e5) {
                                                zf4.g(e5, true);
                                            }
                                            whbVar4.Y0 = null;
                                        }
                                        File file31 = whbVar4.X0;
                                        if (file31 != null) {
                                            try {
                                                file31.delete();
                                            } catch (Exception e6) {
                                                zf4.g(e6, true);
                                            }
                                            whbVar4.X0 = null;
                                        }
                                        whbVar4.j |= z8;
                                        whbVar4.T0 = arrayList8;
                                        whbVar4.P0 = file21;
                                        whbVar4.Y0 = file20;
                                        whbVar4.R0 = file19;
                                        whbVar4.X0 = file18;
                                        whbVar4.Q0 = file17;
                                        whbVar4.U0 = arrayList7;
                                        gi7Var.run();
                                        break;
                                }
                            }
                        });
                        return;
                    }
                }
                file = null;
                if (whbVar2.u) {
                    int i52 = whbVar2.k0;
                    int i62 = whbVar2.l0;
                    j0 = rkbVar.j0();
                    if (j0 != null) {
                    }
                    imageReceiver = null;
                    if (imageReceiver != null) {
                    }
                }
                z = D;
                file2 = file;
                file3 = null;
                if (z) {
                }
                if (z4) {
                }
                final byte b322 = 0;
                final boolean z722 = this.e;
                final ArrayList arrayList622 = arrayList5;
                final whb whbVar322 = whbVar;
                final File file1622 = file2;
                bm.f3(new Runnable() { // from class: zjb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b322;
                        Runnable runnable = wjbVar;
                        ArrayList arrayList7 = arrayList4;
                        File file17 = file5;
                        File file18 = file3;
                        File file19 = file4;
                        File file20 = file1622;
                        File file21 = L;
                        ArrayList arrayList8 = arrayList622;
                        boolean z8 = z722;
                        whb whbVar4 = whbVar322;
                        switch (b4) {
                            case 0:
                                wjb wjbVar2 = (wjb) runnable;
                                try {
                                    File file22 = whbVar4.P0;
                                    if (file22 != null) {
                                        file22.delete();
                                    }
                                } catch (Exception unused) {
                                }
                                try {
                                    File file23 = whbVar4.R0;
                                    if (file23 != null) {
                                        file23.delete();
                                    }
                                } catch (Exception unused2) {
                                }
                                try {
                                    File file24 = whbVar4.Q0;
                                    if (file24 != null) {
                                        file24.delete();
                                    }
                                } catch (Exception unused3) {
                                }
                                whbVar4.P0 = null;
                                whbVar4.R0 = null;
                                whbVar4.Q0 = null;
                                File file25 = whbVar4.Y0;
                                if (file25 != null) {
                                    try {
                                        file25.delete();
                                    } catch (Exception e3) {
                                        zf4.g(e3, true);
                                    }
                                    whbVar4.Y0 = null;
                                }
                                File file26 = whbVar4.X0;
                                if (file26 != null) {
                                    try {
                                        file26.delete();
                                    } catch (Exception e4) {
                                        zf4.g(e4, true);
                                    }
                                    whbVar4.X0 = null;
                                }
                                whbVar4.j |= z8;
                                whbVar4.T0 = arrayList8;
                                whbVar4.P0 = file21;
                                whbVar4.Y0 = file20;
                                whbVar4.R0 = file19;
                                whbVar4.X0 = file18;
                                whbVar4.Q0 = file17;
                                whbVar4.U0 = arrayList7;
                                wjbVar2.run();
                                break;
                            default:
                                gi7 gi7Var = (gi7) runnable;
                                try {
                                    File file27 = whbVar4.P0;
                                    if (file27 != null) {
                                        file27.delete();
                                    }
                                } catch (Exception unused4) {
                                }
                                try {
                                    File file28 = whbVar4.R0;
                                    if (file28 != null) {
                                        file28.delete();
                                    }
                                } catch (Exception unused5) {
                                }
                                try {
                                    File file29 = whbVar4.Q0;
                                    if (file29 != null) {
                                        file29.delete();
                                    }
                                } catch (Exception unused6) {
                                }
                                whbVar4.P0 = null;
                                whbVar4.R0 = null;
                                whbVar4.Q0 = null;
                                File file30 = whbVar4.Y0;
                                if (file30 != null) {
                                    try {
                                        file30.delete();
                                    } catch (Exception e5) {
                                        zf4.g(e5, true);
                                    }
                                    whbVar4.Y0 = null;
                                }
                                File file31 = whbVar4.X0;
                                if (file31 != null) {
                                    try {
                                        file31.delete();
                                    } catch (Exception e6) {
                                        zf4.g(e6, true);
                                    }
                                    whbVar4.X0 = null;
                                }
                                whbVar4.j |= z8;
                                whbVar4.T0 = arrayList8;
                                whbVar4.P0 = file21;
                                whbVar4.Y0 = file20;
                                whbVar4.R0 = file19;
                                whbVar4.X0 = file18;
                                whbVar4.Q0 = file17;
                                whbVar4.U0 = arrayList7;
                                gi7Var.run();
                                break;
                        }
                    }
                });
                return;
            default:
                nlb nlbVar2 = (nlb) kv7Var;
                rkb rkbVar2 = (rkb) obj3;
                final whb whbVar4 = (whb) obj2;
                final gi7 gi7Var = (gi7) obj;
                int i11 = nlbVar2.c;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                rkbVar2.k0(arrayList8, false, false, false, false, whbVar4);
                if (whbVar4.K) {
                    z2 = z4;
                } else {
                    z2 = z4;
                    whbVar4.S0 = Utilities.k(rkbVar2.getLcm(), 7500L, 5000L);
                }
                List<TLRPC.InputDocument> masks2 = rkbVar2.getMasks();
                final ArrayList arrayList9 = masks2 != null ? new ArrayList(masks2) : null;
                boolean z8 = whbVar4.K;
                boolean D2 = whbVar4.D();
                arrayList8.clear();
                final Bitmap k03 = rkbVar2.k0(arrayList8, true, false, false, !z8, whbVar4);
                ArrayList arrayList10 = arrayList8.isEmpty() ? null : arrayList8;
                final File w2 = whb.w(i11, "png");
                arrayList7.add(new Runnable() { // from class: akb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b2;
                        File file17 = w2;
                        Bitmap bitmap = k03;
                        try {
                            try {
                                switch (b4) {
                                    case 0:
                                        try {
                                            bitmap.compress(Bitmap.CompressFormat.PNG, 87, new FileOutputStream(file17));
                                            return;
                                        } catch (Exception e3) {
                                            zf4.g(e3, true);
                                            return;
                                        }
                                    case 1:
                                        try {
                                            bitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(file17));
                                            if (bitmap.isRecycled()) {
                                                return;
                                            }
                                        } catch (Exception e4) {
                                            zf4.g(e4, true);
                                            if (bitmap.isRecycled()) {
                                                return;
                                            }
                                        }
                                        bitmap.recycle();
                                        return;
                                    case 2:
                                        try {
                                            bitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(file17));
                                        } catch (Exception e5) {
                                            zf4.g(e5, true);
                                        }
                                        return;
                                    case 3:
                                        try {
                                            bitmap.compress(Bitmap.CompressFormat.PNG, 87, new FileOutputStream(file17));
                                            return;
                                        } catch (Exception e6) {
                                            zf4.g(e6, true);
                                            return;
                                        }
                                    default:
                                        try {
                                            bitmap.compress(Bitmap.CompressFormat.PNG, 87, new FileOutputStream(file17));
                                            return;
                                        } catch (Exception e7) {
                                            zf4.g(e7, true);
                                            return;
                                        }
                                }
                            } finally {
                                bm.z2(bitmap);
                            }
                        } catch (Throwable th2) {
                            if (!bitmap.isRecycled()) {
                                bitmap.recycle();
                            }
                            throw th2;
                        }
                    }
                });
                if (whbVar4.u) {
                    long j3 = whbVar4.z0;
                    if (j3 != Long.MIN_VALUE) {
                        Drawable drawable2 = whbVar4.x0;
                        if (drawable2 == null) {
                            drawable2 = gv8.d(null, i11, j3, nlbVar2.d2);
                        }
                        if (drawable2 != null) {
                            final File w3 = whb.w(i11, "webp");
                            final Bitmap createBitmap3 = Bitmap.createBitmap(i3, i2, Bitmap.Config.ARGB_8888);
                            whb.j(new Canvas(createBitmap3), drawable2, createBitmap3.getWidth(), createBitmap3.getHeight());
                            final byte b4 = 1;
                            arrayList7.add(new Runnable() { // from class: akb
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b42 = b4;
                                    File file17 = w3;
                                    Bitmap bitmap = createBitmap3;
                                    try {
                                        try {
                                            switch (b42) {
                                                case 0:
                                                    try {
                                                        bitmap.compress(Bitmap.CompressFormat.PNG, 87, new FileOutputStream(file17));
                                                        return;
                                                    } catch (Exception e3) {
                                                        zf4.g(e3, true);
                                                        return;
                                                    }
                                                case 1:
                                                    try {
                                                        bitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(file17));
                                                        if (bitmap.isRecycled()) {
                                                            return;
                                                        }
                                                    } catch (Exception e4) {
                                                        zf4.g(e4, true);
                                                        if (bitmap.isRecycled()) {
                                                            return;
                                                        }
                                                    }
                                                    bitmap.recycle();
                                                    return;
                                                case 2:
                                                    try {
                                                        bitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(file17));
                                                    } catch (Exception e5) {
                                                        zf4.g(e5, true);
                                                    }
                                                    return;
                                                case 3:
                                                    try {
                                                        bitmap.compress(Bitmap.CompressFormat.PNG, 87, new FileOutputStream(file17));
                                                        return;
                                                    } catch (Exception e6) {
                                                        zf4.g(e6, true);
                                                        return;
                                                    }
                                                default:
                                                    try {
                                                        bitmap.compress(Bitmap.CompressFormat.PNG, 87, new FileOutputStream(file17));
                                                        return;
                                                    } catch (Exception e7) {
                                                        zf4.g(e7, true);
                                                        return;
                                                    }
                                            }
                                        } finally {
                                            bm.z2(bitmap);
                                        }
                                    } catch (Throwable th2) {
                                        if (!bitmap.isRecycled()) {
                                            bitmap.recycle();
                                        }
                                        throw th2;
                                    }
                                }
                            });
                            file8 = w3;
                            if (whbVar4.u && whbVar4.K) {
                                int i12 = whbVar4.k0;
                                int i13 = whbVar4.l0;
                                j02 = rkbVar2.j0();
                                if (j02 != null) {
                                    ba7 ba7Var2 = j02.t0;
                                    if (ba7Var2.getChildCount() == 1 && i12 > 0 && i13 > 0 && (ba7Var2.getChildAt(0) instanceof yd2)) {
                                        imageReceiver2 = ((yd2) ba7Var2.getChildAt(0)).getPhotoImage();
                                        if (imageReceiver2 != null) {
                                            float f10 = imageReceiver2.N0;
                                            if (((int) f10) > 0) {
                                                float f11 = imageReceiver2.O0;
                                                if (((int) f11) > 0) {
                                                    float f12 = i12;
                                                    float f13 = i13;
                                                    float max2 = Math.max(f10 / f12, f11 / f13);
                                                    int i14 = (int) ((f12 * max2) / 2.0f);
                                                    int i15 = (int) ((f13 * max2) / 2.0f);
                                                    final Bitmap createBitmap4 = Bitmap.createBitmap(i14, i15, Bitmap.Config.ARGB_8888);
                                                    float[] fArr2 = new float[8];
                                                    file9 = w2;
                                                    int i16 = 0;
                                                    while (true) {
                                                        int[] iArr2 = imageReceiver2.X0;
                                                        file10 = file8;
                                                        if (i16 >= iArr2.length) {
                                                            Canvas canvas2 = new Canvas(createBitmap4);
                                                            Path path2 = new Path();
                                                            canvas2.scale(0.5f, 0.5f);
                                                            RectF rectF2 = bm.P;
                                                            float f14 = (i14 * 2.0f) / 2.0f;
                                                            float f15 = imageReceiver2.N0 / 2.0f;
                                                            float f16 = (i15 * 2.0f) / 2.0f;
                                                            float f17 = imageReceiver2.O0 / 2.0f;
                                                            z3 = D2;
                                                            rectF2.set(f14 - f15, f16 - f17, f15 + f14, f17 + f16);
                                                            path2.addRoundRect(rectF2, fArr2, Path.Direction.CW);
                                                            Paint paint2 = new Paint(1);
                                                            paint2.setColor(-1);
                                                            canvas2.drawPath(path2, paint2);
                                                            final File w4 = whb.w(i11, "webp");
                                                            final byte b5 = 2;
                                                            arrayList7.add(new Runnable() { // from class: akb
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b42 = b5;
                                                                    File file17 = w4;
                                                                    Bitmap bitmap = createBitmap4;
                                                                    try {
                                                                        try {
                                                                            switch (b42) {
                                                                                case 0:
                                                                                    try {
                                                                                        bitmap.compress(Bitmap.CompressFormat.PNG, 87, new FileOutputStream(file17));
                                                                                        return;
                                                                                    } catch (Exception e3) {
                                                                                        zf4.g(e3, true);
                                                                                        return;
                                                                                    }
                                                                                case 1:
                                                                                    try {
                                                                                        bitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(file17));
                                                                                        if (bitmap.isRecycled()) {
                                                                                            return;
                                                                                        }
                                                                                    } catch (Exception e4) {
                                                                                        zf4.g(e4, true);
                                                                                        if (bitmap.isRecycled()) {
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                    bitmap.recycle();
                                                                                    return;
                                                                                case 2:
                                                                                    try {
                                                                                        bitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(file17));
                                                                                    } catch (Exception e5) {
                                                                                        zf4.g(e5, true);
                                                                                    }
                                                                                    return;
                                                                                case 3:
                                                                                    try {
                                                                                        bitmap.compress(Bitmap.CompressFormat.PNG, 87, new FileOutputStream(file17));
                                                                                        return;
                                                                                    } catch (Exception e6) {
                                                                                        zf4.g(e6, true);
                                                                                        return;
                                                                                    }
                                                                                default:
                                                                                    try {
                                                                                        bitmap.compress(Bitmap.CompressFormat.PNG, 87, new FileOutputStream(file17));
                                                                                        return;
                                                                                    } catch (Exception e7) {
                                                                                        zf4.g(e7, true);
                                                                                        return;
                                                                                    }
                                                                            }
                                                                        } finally {
                                                                            bm.z2(bitmap);
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        if (!bitmap.isRecycled()) {
                                                                            bitmap.recycle();
                                                                        }
                                                                        throw th2;
                                                                    }
                                                                }
                                                            });
                                                            file11 = w4;
                                                            if (rkbVar2.l0()) {
                                                                if (z3) {
                                                                    file12 = null;
                                                                } else {
                                                                    final Bitmap k04 = rkbVar2.k0(new ArrayList(), false, true, false, false, whbVar4);
                                                                    file12 = whb.w(i11, "png");
                                                                    final byte b6 = 3;
                                                                    arrayList7.add(new Runnable() { // from class: akb
                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            byte b42 = b6;
                                                                            File file17 = file12;
                                                                            Bitmap bitmap = k04;
                                                                            try {
                                                                                try {
                                                                                    switch (b42) {
                                                                                        case 0:
                                                                                            try {
                                                                                                bitmap.compress(Bitmap.CompressFormat.PNG, 87, new FileOutputStream(file17));
                                                                                                return;
                                                                                            } catch (Exception e3) {
                                                                                                zf4.g(e3, true);
                                                                                                return;
                                                                                            }
                                                                                        case 1:
                                                                                            try {
                                                                                                bitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(file17));
                                                                                                if (bitmap.isRecycled()) {
                                                                                                    return;
                                                                                                }
                                                                                            } catch (Exception e4) {
                                                                                                zf4.g(e4, true);
                                                                                                if (bitmap.isRecycled()) {
                                                                                                    return;
                                                                                                }
                                                                                            }
                                                                                            bitmap.recycle();
                                                                                            return;
                                                                                        case 2:
                                                                                            try {
                                                                                                bitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(file17));
                                                                                            } catch (Exception e5) {
                                                                                                zf4.g(e5, true);
                                                                                            }
                                                                                            return;
                                                                                        case 3:
                                                                                            try {
                                                                                                bitmap.compress(Bitmap.CompressFormat.PNG, 87, new FileOutputStream(file17));
                                                                                                return;
                                                                                            } catch (Exception e6) {
                                                                                                zf4.g(e6, true);
                                                                                                return;
                                                                                            }
                                                                                        default:
                                                                                            try {
                                                                                                bitmap.compress(Bitmap.CompressFormat.PNG, 87, new FileOutputStream(file17));
                                                                                                return;
                                                                                            } catch (Exception e7) {
                                                                                                zf4.g(e7, true);
                                                                                                return;
                                                                                            }
                                                                                    }
                                                                                } finally {
                                                                                    bm.z2(bitmap);
                                                                                }
                                                                            } catch (Throwable th2) {
                                                                                if (!bitmap.isRecycled()) {
                                                                                    bitmap.recycle();
                                                                                }
                                                                                throw th2;
                                                                            }
                                                                        }
                                                                    });
                                                                }
                                                                if (!z2) {
                                                                    file15 = file12;
                                                                    file14 = null;
                                                                    final File file17 = file9;
                                                                    final byte b7 = 1;
                                                                    final boolean z9 = this.e;
                                                                    final ArrayList arrayList11 = arrayList10;
                                                                    final File file18 = file10;
                                                                    bm.f3(new Runnable() { // from class: zjb
                                                                        @Override // java.lang.Runnable
                                                                        public final void run() {
                                                                            byte b42 = b7;
                                                                            Runnable runnable = gi7Var;
                                                                            ArrayList arrayList72 = arrayList9;
                                                                            File file172 = file14;
                                                                            File file182 = file11;
                                                                            File file19 = file15;
                                                                            File file20 = file18;
                                                                            File file21 = file17;
                                                                            ArrayList arrayList82 = arrayList11;
                                                                            boolean z82 = z9;
                                                                            whb whbVar42 = whbVar4;
                                                                            switch (b42) {
                                                                                case 0:
                                                                                    wjb wjbVar2 = (wjb) runnable;
                                                                                    try {
                                                                                        File file22 = whbVar42.P0;
                                                                                        if (file22 != null) {
                                                                                            file22.delete();
                                                                                        }
                                                                                    } catch (Exception unused) {
                                                                                    }
                                                                                    try {
                                                                                        File file23 = whbVar42.R0;
                                                                                        if (file23 != null) {
                                                                                            file23.delete();
                                                                                        }
                                                                                    } catch (Exception unused2) {
                                                                                    }
                                                                                    try {
                                                                                        File file24 = whbVar42.Q0;
                                                                                        if (file24 != null) {
                                                                                            file24.delete();
                                                                                        }
                                                                                    } catch (Exception unused3) {
                                                                                    }
                                                                                    whbVar42.P0 = null;
                                                                                    whbVar42.R0 = null;
                                                                                    whbVar42.Q0 = null;
                                                                                    File file25 = whbVar42.Y0;
                                                                                    if (file25 != null) {
                                                                                        try {
                                                                                            file25.delete();
                                                                                        } catch (Exception e3) {
                                                                                            zf4.g(e3, true);
                                                                                        }
                                                                                        whbVar42.Y0 = null;
                                                                                    }
                                                                                    File file26 = whbVar42.X0;
                                                                                    if (file26 != null) {
                                                                                        try {
                                                                                            file26.delete();
                                                                                        } catch (Exception e4) {
                                                                                            zf4.g(e4, true);
                                                                                        }
                                                                                        whbVar42.X0 = null;
                                                                                    }
                                                                                    whbVar42.j |= z82;
                                                                                    whbVar42.T0 = arrayList82;
                                                                                    whbVar42.P0 = file21;
                                                                                    whbVar42.Y0 = file20;
                                                                                    whbVar42.R0 = file19;
                                                                                    whbVar42.X0 = file182;
                                                                                    whbVar42.Q0 = file172;
                                                                                    whbVar42.U0 = arrayList72;
                                                                                    wjbVar2.run();
                                                                                    break;
                                                                                default:
                                                                                    gi7 gi7Var2 = (gi7) runnable;
                                                                                    try {
                                                                                        File file27 = whbVar42.P0;
                                                                                        if (file27 != null) {
                                                                                            file27.delete();
                                                                                        }
                                                                                    } catch (Exception unused4) {
                                                                                    }
                                                                                    try {
                                                                                        File file28 = whbVar42.R0;
                                                                                        if (file28 != null) {
                                                                                            file28.delete();
                                                                                        }
                                                                                    } catch (Exception unused5) {
                                                                                    }
                                                                                    try {
                                                                                        File file29 = whbVar42.Q0;
                                                                                        if (file29 != null) {
                                                                                            file29.delete();
                                                                                        }
                                                                                    } catch (Exception unused6) {
                                                                                    }
                                                                                    whbVar42.P0 = null;
                                                                                    whbVar42.R0 = null;
                                                                                    whbVar42.Q0 = null;
                                                                                    File file30 = whbVar42.Y0;
                                                                                    if (file30 != null) {
                                                                                        try {
                                                                                            file30.delete();
                                                                                        } catch (Exception e5) {
                                                                                            zf4.g(e5, true);
                                                                                        }
                                                                                        whbVar42.Y0 = null;
                                                                                    }
                                                                                    File file31 = whbVar42.X0;
                                                                                    if (file31 != null) {
                                                                                        try {
                                                                                            file31.delete();
                                                                                        } catch (Exception e6) {
                                                                                            zf4.g(e6, true);
                                                                                        }
                                                                                        whbVar42.X0 = null;
                                                                                    }
                                                                                    whbVar42.j |= z82;
                                                                                    whbVar42.T0 = arrayList82;
                                                                                    whbVar42.P0 = file21;
                                                                                    whbVar42.Y0 = file20;
                                                                                    whbVar42.R0 = file19;
                                                                                    whbVar42.X0 = file182;
                                                                                    whbVar42.Q0 = file172;
                                                                                    whbVar42.U0 = arrayList72;
                                                                                    gi7Var2.run();
                                                                                    break;
                                                                            }
                                                                        }
                                                                    });
                                                                    size = arrayList7.size();
                                                                    i = 0;
                                                                    while (i < size) {
                                                                        Object obj4 = arrayList7.get(i);
                                                                        i++;
                                                                        ((Runnable) obj4).run();
                                                                    }
                                                                    return;
                                                                }
                                                                final Bitmap blurBitmap2 = rkbVar2.getBlurBitmap();
                                                                file13 = whb.w(i11, "png");
                                                                final byte b8 = 4;
                                                                arrayList7.add(new Runnable() { // from class: akb
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b42 = b8;
                                                                        File file172 = file13;
                                                                        Bitmap bitmap = blurBitmap2;
                                                                        try {
                                                                            try {
                                                                                switch (b42) {
                                                                                    case 0:
                                                                                        try {
                                                                                            bitmap.compress(Bitmap.CompressFormat.PNG, 87, new FileOutputStream(file172));
                                                                                            return;
                                                                                        } catch (Exception e3) {
                                                                                            zf4.g(e3, true);
                                                                                            return;
                                                                                        }
                                                                                    case 1:
                                                                                        try {
                                                                                            bitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(file172));
                                                                                            if (bitmap.isRecycled()) {
                                                                                                return;
                                                                                            }
                                                                                        } catch (Exception e4) {
                                                                                            zf4.g(e4, true);
                                                                                            if (bitmap.isRecycled()) {
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                        bitmap.recycle();
                                                                                        return;
                                                                                    case 2:
                                                                                        try {
                                                                                            bitmap.compress(Bitmap.CompressFormat.WEBP, 100, new FileOutputStream(file172));
                                                                                        } catch (Exception e5) {
                                                                                            zf4.g(e5, true);
                                                                                        }
                                                                                        return;
                                                                                    case 3:
                                                                                        try {
                                                                                            bitmap.compress(Bitmap.CompressFormat.PNG, 87, new FileOutputStream(file172));
                                                                                            return;
                                                                                        } catch (Exception e6) {
                                                                                            zf4.g(e6, true);
                                                                                            return;
                                                                                        }
                                                                                    default:
                                                                                        try {
                                                                                            bitmap.compress(Bitmap.CompressFormat.PNG, 87, new FileOutputStream(file172));
                                                                                            return;
                                                                                        } catch (Exception e7) {
                                                                                            zf4.g(e7, true);
                                                                                            return;
                                                                                        }
                                                                                }
                                                                            } finally {
                                                                                bm.z2(bitmap);
                                                                            }
                                                                        } catch (Throwable th2) {
                                                                            if (!bitmap.isRecycled()) {
                                                                                bitmap.recycle();
                                                                            }
                                                                            throw th2;
                                                                        }
                                                                    }
                                                                });
                                                            } else {
                                                                file12 = whbVar4.R0;
                                                                file13 = whbVar4.Q0;
                                                            }
                                                            file15 = file12;
                                                            file14 = file13;
                                                            final File file172 = file9;
                                                            final byte b72 = 1;
                                                            final boolean z92 = this.e;
                                                            final ArrayList arrayList112 = arrayList10;
                                                            final File file182 = file10;
                                                            bm.f3(new Runnable() { // from class: zjb
                                                                @Override // java.lang.Runnable
                                                                public final void run() {
                                                                    byte b42 = b72;
                                                                    Runnable runnable = gi7Var;
                                                                    ArrayList arrayList72 = arrayList9;
                                                                    File file1722 = file14;
                                                                    File file1822 = file11;
                                                                    File file19 = file15;
                                                                    File file20 = file182;
                                                                    File file21 = file172;
                                                                    ArrayList arrayList82 = arrayList112;
                                                                    boolean z82 = z92;
                                                                    whb whbVar42 = whbVar4;
                                                                    switch (b42) {
                                                                        case 0:
                                                                            wjb wjbVar2 = (wjb) runnable;
                                                                            try {
                                                                                File file22 = whbVar42.P0;
                                                                                if (file22 != null) {
                                                                                    file22.delete();
                                                                                }
                                                                            } catch (Exception unused) {
                                                                            }
                                                                            try {
                                                                                File file23 = whbVar42.R0;
                                                                                if (file23 != null) {
                                                                                    file23.delete();
                                                                                }
                                                                            } catch (Exception unused2) {
                                                                            }
                                                                            try {
                                                                                File file24 = whbVar42.Q0;
                                                                                if (file24 != null) {
                                                                                    file24.delete();
                                                                                }
                                                                            } catch (Exception unused3) {
                                                                            }
                                                                            whbVar42.P0 = null;
                                                                            whbVar42.R0 = null;
                                                                            whbVar42.Q0 = null;
                                                                            File file25 = whbVar42.Y0;
                                                                            if (file25 != null) {
                                                                                try {
                                                                                    file25.delete();
                                                                                } catch (Exception e3) {
                                                                                    zf4.g(e3, true);
                                                                                }
                                                                                whbVar42.Y0 = null;
                                                                            }
                                                                            File file26 = whbVar42.X0;
                                                                            if (file26 != null) {
                                                                                try {
                                                                                    file26.delete();
                                                                                } catch (Exception e4) {
                                                                                    zf4.g(e4, true);
                                                                                }
                                                                                whbVar42.X0 = null;
                                                                            }
                                                                            whbVar42.j |= z82;
                                                                            whbVar42.T0 = arrayList82;
                                                                            whbVar42.P0 = file21;
                                                                            whbVar42.Y0 = file20;
                                                                            whbVar42.R0 = file19;
                                                                            whbVar42.X0 = file1822;
                                                                            whbVar42.Q0 = file1722;
                                                                            whbVar42.U0 = arrayList72;
                                                                            wjbVar2.run();
                                                                            break;
                                                                        default:
                                                                            gi7 gi7Var2 = (gi7) runnable;
                                                                            try {
                                                                                File file27 = whbVar42.P0;
                                                                                if (file27 != null) {
                                                                                    file27.delete();
                                                                                }
                                                                            } catch (Exception unused4) {
                                                                            }
                                                                            try {
                                                                                File file28 = whbVar42.R0;
                                                                                if (file28 != null) {
                                                                                    file28.delete();
                                                                                }
                                                                            } catch (Exception unused5) {
                                                                            }
                                                                            try {
                                                                                File file29 = whbVar42.Q0;
                                                                                if (file29 != null) {
                                                                                    file29.delete();
                                                                                }
                                                                            } catch (Exception unused6) {
                                                                            }
                                                                            whbVar42.P0 = null;
                                                                            whbVar42.R0 = null;
                                                                            whbVar42.Q0 = null;
                                                                            File file30 = whbVar42.Y0;
                                                                            if (file30 != null) {
                                                                                try {
                                                                                    file30.delete();
                                                                                } catch (Exception e5) {
                                                                                    zf4.g(e5, true);
                                                                                }
                                                                                whbVar42.Y0 = null;
                                                                            }
                                                                            File file31 = whbVar42.X0;
                                                                            if (file31 != null) {
                                                                                try {
                                                                                    file31.delete();
                                                                                } catch (Exception e6) {
                                                                                    zf4.g(e6, true);
                                                                                }
                                                                                whbVar42.X0 = null;
                                                                            }
                                                                            whbVar42.j |= z82;
                                                                            whbVar42.T0 = arrayList82;
                                                                            whbVar42.P0 = file21;
                                                                            whbVar42.Y0 = file20;
                                                                            whbVar42.R0 = file19;
                                                                            whbVar42.X0 = file1822;
                                                                            whbVar42.Q0 = file1722;
                                                                            whbVar42.U0 = arrayList72;
                                                                            gi7Var2.run();
                                                                            break;
                                                                    }
                                                                }
                                                            });
                                                            size = arrayList7.size();
                                                            i = 0;
                                                            while (i < size) {
                                                            }
                                                            return;
                                                        }
                                                        int i17 = i16 << 1;
                                                        float f18 = iArr2[i16];
                                                        fArr2[i17] = f18;
                                                        fArr2[i17 + 1] = f18;
                                                        i16++;
                                                        file8 = file10;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                imageReceiver2 = null;
                                if (imageReceiver2 != null) {
                                }
                            }
                            file9 = w2;
                            file10 = file8;
                            z3 = D2;
                            file11 = null;
                            if (rkbVar2.l0()) {
                            }
                            file15 = file12;
                            file14 = file13;
                            final File file1722 = file9;
                            final byte b722 = 1;
                            final boolean z922 = this.e;
                            final ArrayList arrayList1122 = arrayList10;
                            final File file1822 = file10;
                            bm.f3(new Runnable() { // from class: zjb
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b42 = b722;
                                    Runnable runnable = gi7Var;
                                    ArrayList arrayList72 = arrayList9;
                                    File file17222 = file14;
                                    File file18222 = file11;
                                    File file19 = file15;
                                    File file20 = file1822;
                                    File file21 = file1722;
                                    ArrayList arrayList82 = arrayList1122;
                                    boolean z82 = z922;
                                    whb whbVar42 = whbVar4;
                                    switch (b42) {
                                        case 0:
                                            wjb wjbVar2 = (wjb) runnable;
                                            try {
                                                File file22 = whbVar42.P0;
                                                if (file22 != null) {
                                                    file22.delete();
                                                }
                                            } catch (Exception unused) {
                                            }
                                            try {
                                                File file23 = whbVar42.R0;
                                                if (file23 != null) {
                                                    file23.delete();
                                                }
                                            } catch (Exception unused2) {
                                            }
                                            try {
                                                File file24 = whbVar42.Q0;
                                                if (file24 != null) {
                                                    file24.delete();
                                                }
                                            } catch (Exception unused3) {
                                            }
                                            whbVar42.P0 = null;
                                            whbVar42.R0 = null;
                                            whbVar42.Q0 = null;
                                            File file25 = whbVar42.Y0;
                                            if (file25 != null) {
                                                try {
                                                    file25.delete();
                                                } catch (Exception e3) {
                                                    zf4.g(e3, true);
                                                }
                                                whbVar42.Y0 = null;
                                            }
                                            File file26 = whbVar42.X0;
                                            if (file26 != null) {
                                                try {
                                                    file26.delete();
                                                } catch (Exception e4) {
                                                    zf4.g(e4, true);
                                                }
                                                whbVar42.X0 = null;
                                            }
                                            whbVar42.j |= z82;
                                            whbVar42.T0 = arrayList82;
                                            whbVar42.P0 = file21;
                                            whbVar42.Y0 = file20;
                                            whbVar42.R0 = file19;
                                            whbVar42.X0 = file18222;
                                            whbVar42.Q0 = file17222;
                                            whbVar42.U0 = arrayList72;
                                            wjbVar2.run();
                                            break;
                                        default:
                                            gi7 gi7Var2 = (gi7) runnable;
                                            try {
                                                File file27 = whbVar42.P0;
                                                if (file27 != null) {
                                                    file27.delete();
                                                }
                                            } catch (Exception unused4) {
                                            }
                                            try {
                                                File file28 = whbVar42.R0;
                                                if (file28 != null) {
                                                    file28.delete();
                                                }
                                            } catch (Exception unused5) {
                                            }
                                            try {
                                                File file29 = whbVar42.Q0;
                                                if (file29 != null) {
                                                    file29.delete();
                                                }
                                            } catch (Exception unused6) {
                                            }
                                            whbVar42.P0 = null;
                                            whbVar42.R0 = null;
                                            whbVar42.Q0 = null;
                                            File file30 = whbVar42.Y0;
                                            if (file30 != null) {
                                                try {
                                                    file30.delete();
                                                } catch (Exception e5) {
                                                    zf4.g(e5, true);
                                                }
                                                whbVar42.Y0 = null;
                                            }
                                            File file31 = whbVar42.X0;
                                            if (file31 != null) {
                                                try {
                                                    file31.delete();
                                                } catch (Exception e6) {
                                                    zf4.g(e6, true);
                                                }
                                                whbVar42.X0 = null;
                                            }
                                            whbVar42.j |= z82;
                                            whbVar42.T0 = arrayList82;
                                            whbVar42.P0 = file21;
                                            whbVar42.Y0 = file20;
                                            whbVar42.R0 = file19;
                                            whbVar42.X0 = file18222;
                                            whbVar42.Q0 = file17222;
                                            whbVar42.U0 = arrayList72;
                                            gi7Var2.run();
                                            break;
                                    }
                                }
                            });
                            size = arrayList7.size();
                            i = 0;
                            while (i < size) {
                            }
                            return;
                        }
                    }
                }
                file8 = null;
                if (whbVar4.u) {
                    int i122 = whbVar4.k0;
                    int i132 = whbVar4.l0;
                    j02 = rkbVar2.j0();
                    if (j02 != null) {
                    }
                    imageReceiver2 = null;
                    if (imageReceiver2 != null) {
                    }
                }
                file9 = w2;
                file10 = file8;
                z3 = D2;
                file11 = null;
                if (rkbVar2.l0()) {
                }
                file15 = file12;
                file14 = file13;
                final File file17222 = file9;
                final byte b7222 = 1;
                final boolean z9222 = this.e;
                final ArrayList arrayList11222 = arrayList10;
                final File file18222 = file10;
                bm.f3(new Runnable() { // from class: zjb
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b42 = b7222;
                        Runnable runnable = gi7Var;
                        ArrayList arrayList72 = arrayList9;
                        File file172222 = file14;
                        File file182222 = file11;
                        File file19 = file15;
                        File file20 = file18222;
                        File file21 = file17222;
                        ArrayList arrayList82 = arrayList11222;
                        boolean z82 = z9222;
                        whb whbVar42 = whbVar4;
                        switch (b42) {
                            case 0:
                                wjb wjbVar2 = (wjb) runnable;
                                try {
                                    File file22 = whbVar42.P0;
                                    if (file22 != null) {
                                        file22.delete();
                                    }
                                } catch (Exception unused) {
                                }
                                try {
                                    File file23 = whbVar42.R0;
                                    if (file23 != null) {
                                        file23.delete();
                                    }
                                } catch (Exception unused2) {
                                }
                                try {
                                    File file24 = whbVar42.Q0;
                                    if (file24 != null) {
                                        file24.delete();
                                    }
                                } catch (Exception unused3) {
                                }
                                whbVar42.P0 = null;
                                whbVar42.R0 = null;
                                whbVar42.Q0 = null;
                                File file25 = whbVar42.Y0;
                                if (file25 != null) {
                                    try {
                                        file25.delete();
                                    } catch (Exception e3) {
                                        zf4.g(e3, true);
                                    }
                                    whbVar42.Y0 = null;
                                }
                                File file26 = whbVar42.X0;
                                if (file26 != null) {
                                    try {
                                        file26.delete();
                                    } catch (Exception e4) {
                                        zf4.g(e4, true);
                                    }
                                    whbVar42.X0 = null;
                                }
                                whbVar42.j |= z82;
                                whbVar42.T0 = arrayList82;
                                whbVar42.P0 = file21;
                                whbVar42.Y0 = file20;
                                whbVar42.R0 = file19;
                                whbVar42.X0 = file182222;
                                whbVar42.Q0 = file172222;
                                whbVar42.U0 = arrayList72;
                                wjbVar2.run();
                                break;
                            default:
                                gi7 gi7Var2 = (gi7) runnable;
                                try {
                                    File file27 = whbVar42.P0;
                                    if (file27 != null) {
                                        file27.delete();
                                    }
                                } catch (Exception unused4) {
                                }
                                try {
                                    File file28 = whbVar42.R0;
                                    if (file28 != null) {
                                        file28.delete();
                                    }
                                } catch (Exception unused5) {
                                }
                                try {
                                    File file29 = whbVar42.Q0;
                                    if (file29 != null) {
                                        file29.delete();
                                    }
                                } catch (Exception unused6) {
                                }
                                whbVar42.P0 = null;
                                whbVar42.R0 = null;
                                whbVar42.Q0 = null;
                                File file30 = whbVar42.Y0;
                                if (file30 != null) {
                                    try {
                                        file30.delete();
                                    } catch (Exception e5) {
                                        zf4.g(e5, true);
                                    }
                                    whbVar42.Y0 = null;
                                }
                                File file31 = whbVar42.X0;
                                if (file31 != null) {
                                    try {
                                        file31.delete();
                                    } catch (Exception e6) {
                                        zf4.g(e6, true);
                                    }
                                    whbVar42.X0 = null;
                                }
                                whbVar42.j |= z82;
                                whbVar42.T0 = arrayList82;
                                whbVar42.P0 = file21;
                                whbVar42.Y0 = file20;
                                whbVar42.R0 = file19;
                                whbVar42.X0 = file182222;
                                whbVar42.Q0 = file172222;
                                whbVar42.U0 = arrayList72;
                                gi7Var2.run();
                                break;
                        }
                    }
                });
                size = arrayList7.size();
                i = 0;
                while (i < size) {
                }
                return;
        }
    }

    public /* synthetic */ xea(nlb nlbVar, rkb rkbVar, int i, int i2, whb whbVar, boolean z, boolean z2, Runnable runnable, byte b) {
        this.a = b;
        this.f = nlbVar;
        this.h = rkbVar;
        this.b = i;
        this.c = i2;
        this.n = whbVar;
        this.d = z;
        this.e = z2;
        this.r = runnable;
    }
}
