// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.util.Pair;
import java.util.List;
import java.util.Random;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu1 implements ResultCallback, ed {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wu1(av1 av1Var, nz3 nz3Var, boolean z, pi7 pi7Var, int i) {
        this.c = av1Var;
        this.d = nz3Var;
        this.b = z;
        this.e = pi7Var;
        this.a = i;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        av1 av1Var = (av1) this.c;
        nz3 nz3Var = (nz3) this.d;
        pi7 pi7Var = (pi7) this.e;
        Pair pair = (Pair) obj;
        if (pair != null) {
            long longValue = ((Long) pair.first).longValue();
            Bitmap bitmap = ((vxc) pair.second).a;
            nz3 nz3Var2 = av1Var.f;
            if (nz3Var2 == null || longValue != nz3Var2.h(av1Var.q ? 1 : 0) || bitmap == null) {
                return;
            }
            ValueAnimator valueAnimator = av1Var.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i = nz3Var.j(this.b ? 1 : 0).settings.intensity;
            List list = ((vxc) pair.second).b;
            pi7Var.R = list;
            long j = av1Var.G.pb;
            if (list != null) {
                pi7Var.S = new Random(j).nextInt(pi7Var.R.size());
            }
            pi7Var.r(i, bitmap);
            pi7Var.s(this.a);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            av1Var.i = ofFloat;
            ofFloat.addUpdateListener(new vu1(pi7Var, (byte) 2));
            av1Var.i.setDuration(250L);
            av1Var.i.start();
        }
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        z84 z84Var = (z84) this.c;
        v84 v84Var = (v84) this.d;
        y57 y57Var = (y57) this.e;
        if (v84Var.getText().toString().length() > this.a) {
            gl.A3(v84Var);
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {v84Var.getText()};
        tL_textWithEntities.entities = ot6.d0(z84Var.a).Y(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        z84Var.a(y57Var, tL_textWithEntities, this.b);
        hdVar.dismiss();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public /* synthetic */ wu1(z84 z84Var, v84 v84Var, int i, y57 y57Var, boolean z) {
        this.c = z84Var;
        this.d = v84Var;
        this.a = i;
        this.e = y57Var;
        this.b = z;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
