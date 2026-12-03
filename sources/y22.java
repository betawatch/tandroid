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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class y22 implements ric {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ric
    public final Object a(Object obj) {
        fd1 fd1Var;
        byte b = this.a;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b2 = 6;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                t87 t87Var = (t87) obj;
                ((g32) obj2).d0 = t87Var;
                return Boolean.valueOf(MediaController.y().p0(jg4.t(t87Var), t87Var, 0L, true, null, 0L));
            case 1:
                mm8 mm8Var = (mm8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                cmb c = mr3.c((xtb.I.o() ? (byte) 3 : (byte) 6) * 0.12f, xtb.Gc);
                c.t = true;
                c.m = xtb.hf;
                imageReceiver.a0(dr5.p(b4d.b(mm8Var.b.geo, es7.W4, es7.x2, 15, Math.min(2, (int) Math.ceil(ol.p)))), null, null, null, new yk2(c), null, 0);
                view.addOnAttachStateChangeListener(new lm8(imageReceiver, objArr == true ? 1 : 0));
                imageReceiver.q0(ol.M(14.0f));
                return new yb1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((w45) obj2).c ? Boolean.FALSE : Boolean.valueOf(!lfc.K(r0.U(r1).f));
            case 3:
                Paint[] paintArr = ((fj5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                t26 t26Var = (t26) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    w22 w22Var = new w22(t26Var.getContext(), new i26(t26Var), false, false, false, t26Var.K1);
                    w22Var.Y0(pf6.M0(2131754421, null));
                    w22Var.d3 = new em4(t26Var, w22Var, objArr2 == true ? 1 : 0, b2);
                    w22Var.setOnDismissListener(new h5((byte) 5));
                    w22Var.X0(1, false);
                    w22Var.v0();
                    MediaController.Z1 = true;
                    w22Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    w22Var.show();
                } else if (num.intValue() == 6 && (fd1Var = t26Var.T1) != null) {
                    fd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                al6 al6Var = (al6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                ol.d3(new wk6(al6Var, r3));
                return Boolean.TRUE;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.getClass();
                if (uRLSpan == null) {
                    return Boolean.FALSE;
                }
                profileActivity.f3(uRLSpan.getURL(), null);
                return Boolean.TRUE;
            case 7:
                int i = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i == -1) {
                    return Boolean.TRUE;
                }
                return Boolean.valueOf(i == 1);
            case 8:
                t87 t87Var2 = (t87) obj;
                ((c7a) obj2).g2 = t87Var2;
                return Boolean.valueOf(MediaController.y().p0(jg4.t(t87Var2), t87Var2, 0L, true, null, 0L));
            case 9:
                m4b m4bVar = (m4b) obj2;
                return m4bVar.r[((Integer) obj).intValue() % m4bVar.r.length];
            case 10:
                nnb nnbVar = (nnb) obj2;
                return nnbVar.r[((Integer) obj).intValue() % nnbVar.r.length];
            case 11:
                return ((View) obj).getParent() != ((qfc) obj2) ? Boolean.FALSE : Boolean.valueOf(!lfc.K(r0.U(r1).f));
            default:
                return new qzc((iu) obj2, (Integer) obj, b2);
        }
    }
}
