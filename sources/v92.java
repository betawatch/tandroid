// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v92 extends xnb {
    public final /* synthetic */ ba2 E;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v92(ba2 ba2Var, Context context, kqb kqbVar) {
        super(12, kqbVar, context);
        this.E = ba2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            ba2 ba2Var = this.E;
            if (ba2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < ba2Var.n.getChildCount(); i5++) {
                    View childAt = ba2Var.n.getChildAt(i5);
                    if (z2) {
                        arrayList.add(childAt);
                    } else if (childAt == this) {
                        z2 = true;
                    }
                }
                float height = this.y - getHeight();
                ValueAnimator valueAnimator = this.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new sm1(arrayList, height, (byte) 4));
                this.x.setInterpolator(t43.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, v92, xnb] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // xnb
    public final void setText(CharSequence charSequence) {
        kqb kqbVar;
        if (charSequence != 0) {
            charSequence = gl.T2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            ba2 ba2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = pqb.p7;
                kqbVar = ((e) ba2Var).resourceProvider;
                charSequence.setSpan(new fp4(i, kqbVar), 0, indexOf, 33);
            }
            qac[] qacVarArr = (qac[]) charSequence.getSpans(0, charSequence.length(), qac.class);
            l7 l7Var = ba2Var.b;
            String obj = (l7Var == null || l7Var.getText() == null) ? "" : ba2Var.b.getText().toString();
            for (int i2 = 0; i2 < qacVarArr.length; i2++) {
                charSequence.setSpan(new r1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(qacVarArr[i2]), charSequence.getSpanEnd(qacVarArr[i2]), 33);
                charSequence.removeSpan(qacVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
