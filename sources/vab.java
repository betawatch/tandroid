// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.view.ContextThemeWrapper;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class vab extends v61 {
    public final xn0 p0;
    public final RectF q0;
    public byte r0;
    public final mbb s0;
    public final wie t0;
    public int u0;
    public boolean v0;

    public vab(mbb mbbVar, ContextThemeWrapper contextThemeWrapper, wie wieVar, tn0 tn0Var) {
        super(wieVar, contextThemeWrapper, false);
        this.q0 = new RectF();
        this.u0 = 8;
        this.t0 = wieVar;
        this.s0 = mbbVar;
        this.p0 = new xn0(tn0Var, this, 0, true);
        setWillNotDraw(false);
        setTextColor(-1);
        setFlickeringLoading(true);
        this.d.x(nm.o());
        removeView(this.r);
        setForeground(aje.W(aje.q1(0.08f, -1), 8, 8));
        setPadding(nm.M(24.0f), 0, nm.M(24.0f), 0);
    }

    @Override // v61, android.view.View
    public void onDraw(Canvas canvas) {
        boolean z = this.l0;
        RectF rectF = this.q0;
        if (z) {
            float c = this.d.c() + getPaddingLeft() + getPaddingRight();
            rectF.set((getMeasuredWidth() - c) / 2.0f, 0.0f, (getMeasuredWidth() + c) / 2.0f, getMeasuredHeight());
        } else {
            rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        }
        super.onDraw(canvas);
    }

    @Override // v61, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.v0) {
            i = View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + ((int) this.d.c()), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        jbb[] jbbVarArr;
        mbb mbbVar = this.s0;
        if (!mbbVar.H || (jbbVarArr = mbbVar.L) == null || jbbVarArr.length <= 0) {
            f = 0.0f;
        }
        super.setAlpha(f);
    }

    public void setCancelState(boolean z) {
        this.r0 = (byte) 2;
        i(ki6.M0(2131752532, null), z, true);
    }

    public void setCutOutState(boolean z) {
        this.r0 = (byte) 0;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        so2 so2Var = new so2(R.drawable.media_magic_cut, 0);
        so2Var.c(nm.M(22.0f));
        so2Var.r = nm.M(1.0f);
        so2Var.s = nm.M(2.0f);
        so2Var.K = 1.2f;
        spannableStringBuilder.setSpan(so2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131745236, null));
        i(spannableStringBuilder, z, true);
    }

    public void setEraseState(boolean z) {
        this.r0 = (byte) 3;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        so2 so2Var = new so2(R.drawable.media_button_erase, 0);
        so2Var.c(nm.M(20.0f));
        so2Var.r = nm.M(-3.0f);
        spannableStringBuilder.setSpan(so2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131745234, null));
        i(spannableStringBuilder, z, true);
    }

    public void setOutlineState(boolean z) {
        this.r0 = (byte) 6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        so2 so2Var = new so2(R.drawable.media_sticker_stroke, 0);
        so2Var.c(nm.M(20.0f));
        so2Var.r = nm.M(-3.0f);
        spannableStringBuilder.setSpan(so2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131745233, null));
        i(spannableStringBuilder, z, true);
    }

    public void setRad(int i) {
        this.u0 = i;
        setForeground(aje.W(aje.u0(aje.c6, this.t0), i, i));
    }

    public void setRestoreState(boolean z) {
        this.r0 = (byte) 4;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        so2 so2Var = new so2(R.drawable.media_button_restore, 0);
        so2Var.c(nm.M(20.0f));
        so2Var.r = nm.M(-3.0f);
        spannableStringBuilder.setSpan(so2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131745232, null));
        i(spannableStringBuilder, z, true);
    }

    public void setUndoCutState(boolean z) {
        this.r0 = (byte) 1;
    }

    public void setUndoState(boolean z) {
        this.r0 = (byte) 5;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("d");
        so2 so2Var = new so2(R.drawable.photo_undo2, 0);
        so2Var.c(nm.M(20.0f));
        so2Var.r = nm.M(-3.0f);
        spannableStringBuilder.setSpan(so2Var, 0, 1, 0);
        spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131745230, null));
        i(spannableStringBuilder, z, true);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (Build.VERSION.SDK_INT < 24) {
            super.setVisibility(8);
        } else {
            super.setVisibility(i);
        }
    }
}
