// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv1 implements ResultCallback, nd {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wv1(aw1 aw1Var, i14 i14Var, boolean z, nl7 nl7Var, int i) {
        this.c = aw1Var;
        this.d = i14Var;
        this.b = z;
        this.e = nl7Var;
        this.a = i;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        ra4 ra4Var = (ra4) this.c;
        na4 na4Var = (na4) this.d;
        u87 u87Var = (u87) this.e;
        if (na4Var.getText().toString().length() > this.a) {
            pl.B3(na4Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {na4Var.getText()};
        tL_textWithEntities.entities = iw6.d0(ra4Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        ra4Var.a(u87Var, tL_textWithEntities, this.b);
        qdVar.dismiss();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        aw1 aw1Var = (aw1) this.c;
        i14 i14Var = (i14) this.d;
        nl7 nl7Var = (nl7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((m1d) pair.second).a;
            i14 i14Var2 = aw1Var.f;
            if (i14Var2 == null || longValue != i14Var2.h(aw1Var.q ? 1 : 0) || bitmap == null) {
                return;
            }
            ValueAnimator valueAnimator = aw1Var.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = i14Var.j(this.b ? 1 : 0).settings.intensity;
            nl7Var.J = ((m1d) pair.second).b;
            nl7Var.h();
            long j = aw1Var.G.qb;
            if (nl7Var.J != null) {
                nl7Var.K = new Random(j).nextInt(nl7Var.J.size());
                nl7Var.h();
            }
            nl7Var.u(i, bitmap);
            nl7Var.v(this.a);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            aw1Var.i = ofFloat;
            ofFloat.addUpdateListener(new vv1(nl7Var, (byte) 2));
            aw1Var.i.setDuration(250L);
            aw1Var.i.start();
        }
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ wv1(ra4 ra4Var, na4 na4Var, int i, u87 u87Var, boolean z) {
        this.c = ra4Var;
        this.d = na4Var;
        this.a = i;
        this.e = u87Var;
        this.b = z;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
