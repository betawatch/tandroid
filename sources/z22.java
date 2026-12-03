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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z22 implements ric {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ric
    public final Object a(Object obj) {
        gd1 gd1Var;
        byte b = this.a;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b2 = 6;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                u87 u87Var = (u87) obj;
                ((h32) obj2).d0 = u87Var;
                return Boolean.valueOf(MediaController.z().q0(en4.t(u87Var), u87Var, 0L, true, null, 0L));
            case 1:
                mm8 mm8Var = (mm8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                cmb c = nr3.c((wtb.I.o() ? (byte) 3 : (byte) 6) * 0.12f, wtb.Gc);
                c.t = true;
                c.m = wtb.hf;
                imageReceiver.a0(er5.p(b4d.b(mm8Var.b.geo, es7.W4, es7.x2, 15, Math.min(2, (int) Math.ceil(pl.p)))), null, null, null, new zk2(c), null, 0);
                view.addOnAttachStateChangeListener(new lm8(imageReceiver, objArr == true ? 1 : 0));
                imageReceiver.q0(pl.M(14.0f));
                return new zb1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((x45) obj2).c ? Boolean.FALSE : Boolean.valueOf(!lfc.K(r0.U(r1).f));
            case 3:
                Paint[] paintArr = ((gj5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                u26 u26Var = (u26) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    x22 x22Var = new x22(u26Var.getContext(), new j26(u26Var), false, false, false, u26Var.K1);
                    x22Var.Y0(qf6.M0(2131754421, null));
                    x22Var.d3 = new em4(u26Var, x22Var, objArr2 == true ? 1 : 0, b2);
                    x22Var.setOnDismissListener(new h5((byte) 5));
                    x22Var.X0(1, false);
                    x22Var.v0();
                    MediaController.Z1 = true;
                    x22Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.x0();
                    x22Var.show();
                } else if (num.intValue() == 6 && (gd1Var = u26Var.T1) != null) {
                    gd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                bl6 bl6Var = (bl6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                pl.e3(new xk6(bl6Var, r3));
                return Boolean.TRUE;
            case 6:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.a7;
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
                u87 u87Var2 = (u87) obj;
                ((c7a) obj2).g2 = u87Var2;
                return Boolean.valueOf(MediaController.z().q0(en4.t(u87Var2), u87Var2, 0L, true, null, 0L));
            case 9:
                m4b m4bVar = (m4b) obj2;
                return m4bVar.r[((Integer) obj).intValue() % m4bVar.r.length];
            case 10:
                nnb nnbVar = (nnb) obj2;
                return nnbVar.r[((Integer) obj).intValue() % nnbVar.r.length];
            case 11:
                return ((View) obj).getParent() != ((qfc) obj2) ? Boolean.FALSE : Boolean.valueOf(!lfc.K(r0.U(r1).f));
            default:
                return new qzc((ju) obj2, (Integer) obj, b2);
        }
    }
}
