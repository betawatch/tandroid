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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wa2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0143  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Bitmap bitmap;
        InputStream open;
        byte b = this.a;
        Bitmap bitmap2 = null;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                bb2 bb2Var = ((xa2) obj).a;
                bb2Var.e.setImageDrawable(bb2Var.r);
                bb2Var.g0.o(R.drawable.msg_addphoto, fj6.M0(2131752136, "ChatSetPhotoOrVideo"), true);
                k2d k2dVar = bb2Var.H0;
                if (k2dVar != null) {
                    k2dVar.photo = null;
                    bb2Var.getMessagesController().n4(bb2Var.H0, true, false);
                }
                bb2Var.T0 = true;
                if (bb2Var.W0 == null) {
                    bb2Var.W0 = new ic9(R.raw.camera_outline, nm.M(50.0f), nm.M(50.0f), false, null);
                }
                bb2Var.g0.e.setTranslationX(-nm.M(8.0f));
                bb2Var.g0.e.setAnimation(bb2Var.W0);
                break;
            case 1:
                id2 id2Var = ((xd2) obj).e;
                if (id2Var != null) {
                    id2Var.n();
                    break;
                }
                break;
            case 2:
                ((he2) obj).p();
                break;
            case 3:
                ((cf2) obj).setVisibility(8);
                break;
            case 4:
                sf2 sf2Var = (sf2) ((sw9) obj).b;
                rf2 rf2Var = sf2Var.b;
                if (rf2Var != null) {
                    rf2Var.a(true);
                }
                sf2Var.a.S5(true);
                break;
            case 5:
                ((uf) obj).a(0);
                break;
            case 6:
                zh2 zh2Var = (zh2) obj;
                f8f f8fVar = zh2Var.Y1;
                if (f8fVar != null) {
                    f8fVar.O(true);
                }
                zh2Var.U0(true);
                break;
            case 7:
                ii2 ii2Var = (ii2) ((oag) obj).a;
                ii2Var.c.j3.O(true);
                ii2Var.o0();
                break;
            case 8:
                ((zi2) obj).invalidateSelf();
                break;
            case 9:
                ((sk2) obj).dismiss();
                break;
            case 10:
                ((en2) obj).g = -1L;
                break;
            case 11:
                ((gn2) obj).a();
                break;
            case 12:
                ((or2) obj).a();
                break;
            case 13:
                ((ms2) obj).invalidateOptionsMenu();
                break;
            case 14:
                ks2 ks2Var = (ks2) obj;
                Runnable runnable = ks2Var.b;
                if (runnable != null) {
                    runnable.run();
                    ks2Var.b = null;
                    break;
                }
                break;
            case 15:
                os2.b((os2) obj);
                break;
            case 16:
                vs2 vs2Var = (vs2) obj;
                ArrayList arrayList = vs2Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((View) obj2).invalidate();
                }
                vs2Var.invalidateSelf();
                break;
            case 17:
                ((kt2) obj).invalidateSelf();
                break;
            case 18:
                lt2 lt2Var = (lt2) obj;
                StringBuilder sb = new StringBuilder("emoji/compound/0_");
                lt2Var.getClass();
                sb.append(lt2Var.a);
                sb.append("_");
                String k = mob.k(sb, lt2Var.b ? 1 : 0, ".png");
                HashMap hashMap = oz3.a;
                try {
                    int i2 = nm.p > 1.0f ? 1 : 2;
                    try {
                        open = a.b.getAssets().open(k);
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = i2;
                        bitmap = BitmapFactory.decodeStream(open, null, options);
                    } catch (Throwable th) {
                        th = th;
                        bitmap = null;
                    }
                } catch (Throwable th2) {
                    if (z21.a) {
                        ug4.e("Error loading emoji", th2);
                    }
                }
                try {
                    open.close();
                } catch (Throwable th3) {
                    th = th3;
                    ug4.g(th, true);
                    bitmap2 = bitmap;
                    if (bitmap2 != null) {
                    }
                    lt2.f.remove(Integer.valueOf(lt2Var.c));
                    return;
                }
                bitmap2 = bitmap;
                if (bitmap2 != null) {
                    lt2.e.put(lt2Var.c, bitmap2);
                    xq3 xq3Var = oz3.l;
                    nm.r(xq3Var);
                    nm.h3(xq3Var);
                }
                lt2.f.remove(Integer.valueOf(lt2Var.c));
            case 19:
                ((d50) obj).o(true);
                break;
            case 20:
                ((ly2) obj).a.d();
                break;
            case 21:
                yz2 yz2Var = (yz2) obj;
                long j = yz2Var.b;
                if (j > 0) {
                    long j2 = j - 1;
                    yz2Var.b = j2;
                    yz2Var.a.m(j2);
                }
                if (yz2Var.b <= 0) {
                    yz2Var.c = false;
                }
                if (yz2Var.c) {
                    nm.i3(yz2Var.d, 1000L);
                    break;
                }
                break;
            case 22:
                ((o03) obj).X1.O(true);
                break;
            case 23:
                d33 d33Var = (d33) ((vc) obj).d;
                ukc ukcVar = d33Var.X1;
                e eVar = d33Var.Z1;
                u33 u33Var = new u33(eVar, ukcVar, d33Var.a2, d33Var.S1.size() > 1, d33Var.R1);
                if (eVar.getParentActivity() == null) {
                    u33Var.show();
                    break;
                } else {
                    eVar.showDialog(u33Var);
                    break;
                }
            case 24:
                ((l43) obj).e().r(new q05("Failed to launch the selector UI. Hint: ensure the `context` parameter is an Activity-based context.", (byte) 2));
                break;
            case 25:
                o53 o53Var = (o53) obj;
                n74 n74Var = o53Var.b.M;
                if (n74Var != null) {
                    n74Var.b();
                }
                o53Var.b.k();
                break;
            case 26:
                ((ValueAnimator) obj).start();
                break;
            case 27:
                e eVar2 = ((y63) obj).k2.s;
                if (!(eVar2 instanceof yv1)) {
                    e R = LaunchActivity.R();
                    if (R != null) {
                        R.showDialog(new dv8(eVar2, 11, false));
                        break;
                    }
                } else {
                    eVar2.showDialog(new dv8(eVar2, 11, false));
                    break;
                }
                break;
            case 28:
                jc3 jc3Var = (jc3) obj;
                al Q = jc3Var.Q();
                jc3Var.V(Q, 1028, new fc3(Q));
                jc3Var.f.d();
                break;
            default:
                sc3 sc3Var = (sc3) obj;
                if (sc3Var.d0 >= 300000) {
                    sc3Var.n.t();
                    sc3Var.d0 = 0L;
                    break;
                }
                break;
        }
    }
}
