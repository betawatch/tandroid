// default package

import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.URLSpan;
import android.util.SparseIntArray;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x22 implements e8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // e8f
    public final Object a(Object obj) {
        vd1 vd1Var;
        byte b = this.a;
        byte b2 = 3;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                xa7 xa7Var = (xa7) obj;
                ((f32) obj2).g0 = xa7Var;
                return Boolean.valueOf(MediaController.x().m0(ss6.t(xa7Var), xa7Var, 0L, true, null, 0L));
            case 1:
                sp8 sp8Var = (sp8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                lob c = at3.c((aje.I.o() ? 3 : 6) * 0.12f, aje.Ac);
                c.s = true;
                c.l = aje.bf;
                imageReceiver.Y(yt5.p(zuf.b(sp8Var.b.geo, yv7.W4, yv7.x2, 15, Math.min(2, (int) Math.ceil(nm.p)))), null, null, null, new cl2(c), null, 0);
                view.addOnAttachStateChangeListener(new rp8(imageReceiver, (byte) 0));
                imageReceiver.o0(nm.M(14.0f));
                return new oc1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), r6, (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((y85) obj2).c ? Boolean.FALSE : Boolean.valueOf(!o4f.K(r0.W(r1).f));
            case 3:
                Paint[] paintArr = ((yl5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                t56 t56Var = (t56) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    v22 v22Var = new v22(t56Var.getContext(), new vh1(t56Var), false, false, false, t56Var.v1);
                    v22Var.Y0(ki6.M0(2131754421, null));
                    v22Var.g3 = new jf4(t56Var, v22Var, r6, (byte) 10);
                    v22Var.setOnDismissListener(new h5((byte) 5));
                    v22Var.X0(1, false);
                    v22Var.v0();
                    MediaController.Q1 = true;
                    v22Var.s1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    v22Var.show();
                } else if (num.intValue() == 6 && (vd1Var = t56Var.E1) != null) {
                    vd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                zn6 zn6Var = (zn6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                nm.h3(new vn6(zn6Var, b2));
                return Boolean.TRUE;
            case 6:
                n18 n18Var = (n18) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                n18Var.run();
                return Boolean.TRUE;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.o7;
                profileActivity.getClass();
                if (uRLSpan == null) {
                    return Boolean.FALSE;
                }
                profileActivity.C3(uRLSpan.getURL(), null);
                return Boolean.TRUE;
            case 8:
                int i = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i == -1) {
                    return Boolean.TRUE;
                }
                return Boolean.valueOf(i == 1);
            case 9:
                xa7 xa7Var2 = (xa7) obj;
                ((z9a) obj2).j2 = xa7Var2;
                return Boolean.valueOf(MediaController.x().m0(ss6.t(xa7Var2), xa7Var2, 0L, true, null, 0L));
            case 10:
                y6b y6bVar = (y6b) obj2;
                return y6bVar.r[((Integer) obj).intValue() % y6bVar.r.length];
            case 11:
                yce yceVar = (yce) obj2;
                return yceVar.r[((Integer) obj).intValue() % yceVar.r.length];
            case 12:
                return ((View) obj).getParent() != ((t4f) obj2) ? Boolean.FALSE : Boolean.valueOf(!o4f.K(r0.W(r1).f));
            default:
                return new qkf((fv) obj2, (Integer) obj, (byte) 27);
        }
    }
}
