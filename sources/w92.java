// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w92 extends fpb {
    public final /* synthetic */ ca2 E;
    public ValueAnimator x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w92(ca2 ca2Var, Context context, trb trbVar) {
        super(12, trbVar, context);
        this.E = ca2Var;
        this.y = -1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            ca2 ca2Var = this.E;
            if (ca2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < ca2Var.n.getChildCount(); i5++) {
                    View childAt = ca2Var.n.getChildAt(i5);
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
                this.x.setInterpolator(v43.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [fpb, java.lang.Object, w92] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.text.SpannableStringBuilder] */
    @Override // fpb
    public final void setText(CharSequence charSequence) {
        trb trbVar;
        if (charSequence != 0) {
            charSequence = hl.T2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            ca2 ca2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                int i = xrb.p7;
                trbVar = ((e) ca2Var).resourceProvider;
                charSequence.setSpan(new kp4(i, trbVar), 0, indexOf, 33);
            }
            xbc[] xbcVarArr = (xbc[]) charSequence.getSpans(0, charSequence.length(), xbc.class);
            l7 l7Var = ca2Var.b;
            String obj = (l7Var == null || l7Var.getText() == null) ? "" : ca2Var.b.getText().toString();
            for (int i2 = 0; i2 < xbcVarArr.length; i2++) {
                charSequence.setSpan(new r1((Object) this, (Object) obj, (byte) 4), charSequence.getSpanStart(xbcVarArr[i2]), charSequence.getSpanEnd(xbcVarArr[i2]), 33);
                charSequence.removeSpan(xbcVarArr[i2]);
            }
        }
        super.setText(charSequence);
    }
}
