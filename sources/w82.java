// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w82(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0147  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        byte b = this.a;
        Bitmap bitmap2 = null;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                b92 b92Var = ((x82) obj).a;
                b92Var.e.setImageDrawable(b92Var.r);
                b92Var.g0.o(R.drawable.msg_addphoto, md6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                w8d w8dVar = b92Var.H0;
                if (w8dVar != null) {
                    w8dVar.photo = null;
                    b92Var.getMessagesController().n4(b92Var.H0, true, false);
                }
                b92Var.T0 = true;
                if (b92Var.W0 == null) {
                    b92Var.W0 = new n39(R.raw.camera_outline, pm.M(50.0f), pm.M(50.0f), false, null);
                }
                b92Var.g0.e.setTranslationX(-pm.M(8.0f));
                b92Var.g0.e.setAnimation(b92Var.W0);
                break;
            case 1:
                gb2 gb2Var = ((ub2) obj).e;
                if (gb2Var != null) {
                    gb2Var.p();
                    break;
                }
                break;
            case 2:
                ((cc2) obj).y();
                break;
            case 3:
                ((xc2) obj).setVisibility(8);
                break;
            case 4:
                nd2 nd2Var = (nd2) ((mm9) obj).b;
                md2 md2Var = nd2Var.b;
                if (md2Var != null) {
                    md2Var.a(true);
                }
                nd2Var.a.S5(true);
                break;
            case 5:
                ((wf) obj).a(0);
                break;
            case 6:
                rf2 rf2Var = (rf2) obj;
                jgf jgfVar = rf2Var.Y1;
                if (jgfVar != null) {
                    jgfVar.O(true);
                }
                rf2Var.U0(true);
                break;
            case 7:
                ag2 ag2Var = (ag2) ((yhg) obj).b;
                ag2Var.c.j3.O(true);
                ag2Var.m0();
                break;
            case 8:
                ((rg2) obj).invalidateSelf();
                break;
            case 9:
                ((ki2) obj).dismiss();
                break;
            case 10:
                ((uk2) obj).g = -1L;
                break;
            case 11:
                ((wk2) obj).a();
                break;
            case 12:
                ((cp2) obj).a();
                break;
            case 13:
                ((aq2) obj).invalidateOptionsMenu();
                break;
            case 14:
                yp2 yp2Var = (yp2) obj;
                Runnable runnable = yp2Var.b;
                if (runnable != null) {
                    runnable.run();
                    yp2Var.b = null;
                    break;
                }
                break;
            case 15:
                cq2.b((cq2) obj);
                break;
            case 16:
                jq2 jq2Var = (jq2) obj;
                ArrayList arrayList = jq2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                jq2Var.invalidateSelf();
                break;
            case 17:
                ((yq2) obj).invalidateSelf();
                break;
            case 18:
                zq2 zq2Var = (zq2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                zq2Var.getClass();
                sb.append(zq2Var.a);
                sb.append("_");
                String k = dja.k(sb, zq2Var.b ? 1 : 0, ".png");
                HashMap hashMap = lw3.a;
                try {
                    int i2 = pm.p > 1.0f ? 1 : 2;
                    try {
                        InputStream open = a.b.getAssets().open(k);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = i2;
                        bitmap = BitmapFactory.decodeStream(open, null, options);
                        try {
                            open.close();
                        } catch (Throwable th) {
                            th = th;
                            xc4.g(th, true);
                            bitmap2 = bitmap;
                            if (bitmap2 != null) {
                            }
                            zq2.f.remove(Integer.valueOf(zq2Var.c));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = null;
                    }
                    bitmap2 = bitmap;
                } catch (Throwable th3) {
                    if (i21.a) {
                        xc4.e("Error loading emoji", th3);
                    }
                }
                if (bitmap2 != null) {
                    zq2.e.put(zq2Var.c, bitmap2);
                    yn3 yn3Var = lw3.l;
                    pm.r(yn3Var);
                    pm.h3(yn3Var);
                }
                zq2.f.remove(Integer.valueOf(zq2Var.c));
            case 19:
                ((x40) obj).o(true);
                break;
            case 20:
                ((aw2) ((o1) obj).b).d();
                break;
            case 21:
                jx2 jx2Var = (jx2) obj;
                long j = jx2Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    jx2Var.b = j2;
                    jx2Var.a.m(j2);
                }
                if (jx2Var.b <= 0) {
                    jx2Var.c = false;
                }
                if (jx2Var.c) {
                    pm.i3(jx2Var.d, 1000L);
                    break;
                }
                break;
            case 22:
                ((zx2) obj).X1.O(true);
                break;
            case 23:
                m03 m03Var = (m03) ((xc) obj).d;
                ylc ylcVar = m03Var.X1;
                e eVar = m03Var.Z1;
                d13 d13Var = new d13(eVar, ylcVar, m03Var.a2, m03Var.S1.size() > 1, m03Var.R1);
                if (eVar.getParentActivity() == null) {
                    d13Var.show();
                    break;
                } else {
                    eVar.showDialog(d13Var);
                    break;
                }
            case 24:
                ((t13) obj).e().B(new gw4("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 25:
                w23 w23Var = (w23) obj;
                x34 x34Var = w23Var.b.M;
                if (x34Var != null) {
                    x34Var.b();
                }
                w23Var.b.k();
                break;
            case 26:
                ((ValueAnimator) obj).start();
                break;
            case 27:
                e eVar2 = ((j43) ((wh1) obj).l2).s;
                if (!(eVar2 instanceof ku1)) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new gn8(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new gn8(eVar2, 11, false));
                    break;
                }
                break;
            case 28:
                p93 p93Var = (p93) obj;
                cl Q = p93Var.Q();
                p93Var.V(Q, 1028, new l93(Q));
                p93Var.f.d();
                break;
            default:
                y93 y93Var = (y93) obj;
                if (y93Var.d0 >= 300000) {
                    y93Var.n.x();
                    y93Var.d0 = 0L;
                    break;
                }
                break;
        }
    }
}
