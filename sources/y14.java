// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y14 extends View {
    public nn a;
    public ValueAnimator b;
    public float c;

    public TLRPC.Document getDocument() {
        nn nnVar = this.a;
        if (nnVar == null) {
            return null;
        }
        TLRPC.Document document = nnVar.document;
        if (document != null) {
            return document;
        }
        return cn.e(t9f.w0, nnVar.getDocumentId());
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.b) != null) {
                valueAnimator.removeAllListeners();
                this.b.cancel();
            }
            if (z) {
                return;
            }
            float f = this.c;
            if (f != 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                this.b = ofFloat;
                ofFloat.addUpdateListener(new jt1(this, (byte) 24));
                this.b.addListener(new dh2((Object) this, (byte) 20));
                h50.p(5.0f, this.b);
                this.b.setDuration(350L);
                this.b.start();
            }
        }
    }
}
