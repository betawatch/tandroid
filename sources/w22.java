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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w22 implements dqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dqc
    public final Object a(Object obj) {
        qd1 qd1Var;
        byte b = this.a;
        byte b2 = 6;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                fc7 fc7Var = (fc7) obj;
                ((e32) obj2).d0 = fc7Var;
                return Boolean.valueOf(MediaController.y().m0(ho4.t(fc7Var), fc7Var, 0L, true, null, 0L));
            case 1:
                tr8 tr8Var = (tr8) obj2;
                View view = (View) obj;
                ImageReceiver imageReceiver = new ImageReceiver(view);
                tsb c = os3.c((p0c.I.o() ? (byte) 3 : (byte) 6) * 0.12f, p0c.Ac);
                c.s = true;
                c.l = p0c.bf;
                imageReceiver.Y(gu5.p(vbd.b(tr8Var.b.geo, xw7.W4, xw7.x2, 15, Math.min(2, (int) Math.ceil(bm.p)))), null, null, null, new tl2(c), null, 0);
                view.addOnAttachStateChangeListener(new sr8(imageReceiver, objArr == true ? 1 : 0));
                imageReceiver.o0(bm.M(14.0f));
                return new jc1(imageReceiver, view.getContext().getResources().getDrawable(R.drawable.map_pin).mutate(), (byte) 4);
            case 2:
                return ((View) obj).getParent() != ((s75) obj2).c ? Boolean.FALSE : Boolean.valueOf(!jmc.K(r0.W(r1).f));
            case 3:
                Paint[] paintArr = ((im5) obj2).h;
                return paintArr[((Integer) obj).intValue() % paintArr.length];
            case 4:
                y56 y56Var = (y56) obj2;
                Integer num = (Integer) obj;
                if (num.intValue() == 2) {
                    u22 u22Var = new u22(y56Var.getContext(), new n56(y56Var), false, false, false, y56Var.s1);
                    u22Var.Y0(wi6.M0(2131754421, null));
                    u22Var.d3 = new fn4(y56Var, u22Var, objArr2 == true ? 1 : 0, b2);
                    u22Var.setOnDismissListener(new h5((byte) 5));
                    u22Var.X0(1, false);
                    u22Var.v0();
                    MediaController.N1 = true;
                    u22Var.p1.getClass();
                    ChatAttachAlertPhotoLayout.D0();
                    u22Var.show();
                } else if (num.intValue() == 6 && (qd1Var = y56Var.B1) != null) {
                    qd1Var.a();
                }
                return Boolean.TRUE;
            case 5:
                ko6 ko6Var = (ko6) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (tL_error == null || !"PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    return Boolean.FALSE;
                }
                bm.g3(new go6(ko6Var, r3));
                return Boolean.TRUE;
            case 6:
                v28 v28Var = (v28) obj2;
                if (!"STARGIFT_ONCHAIN_PRICE_CHANGED".equals((String) obj)) {
                    return Boolean.FALSE;
                }
                v28Var.run();
                return Boolean.TRUE;
            case 7:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                URLSpan uRLSpan = (URLSpan) obj;
                RectF rectF = ProfileActivity.g7;
                profileActivity.getClass();
                if (uRLSpan == null) {
                    return Boolean.FALSE;
                }
                profileActivity.s3(uRLSpan.getURL(), null);
                return Boolean.TRUE;
            case 8:
                int i = ((SparseIntArray) obj2).get(((Integer) obj).intValue(), -1);
                if (i == -1) {
                    return Boolean.TRUE;
                }
                return Boolean.valueOf(i == 1);
            case 9:
                fc7 fc7Var2 = (fc7) obj;
                ((oca) obj2).g2 = fc7Var2;
                return Boolean.valueOf(MediaController.y().m0(ho4.t(fc7Var2), fc7Var2, 0L, true, null, 0L));
            case 10:
                lab labVar = (lab) obj2;
                return labVar.r[((Integer) obj).intValue() % labVar.r.length];
            case 11:
                fub fubVar = (fub) obj2;
                return fubVar.r[((Integer) obj).intValue() % fubVar.r.length];
            case 12:
                return ((View) obj).getParent() != ((pmc) obj2) ? Boolean.FALSE : Boolean.valueOf(!jmc.K(r0.W(r1).f));
            default:
                return new c5d((tu) obj2, (Integer) obj, (byte) 14);
        }
    }
}
