// default package

import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.MotionEvent;
import android.view.ViewGroup;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class zj2 extends EditTextBoldCursor {
    public static final kka h2;
    public static final kka i2;
    public static final kka j2;
    public static final kka k2;
    public float Q1;
    public float R1;
    public float S1;
    public float T1;
    public eoa U1;
    public eoa V1;
    public eoa W1;
    public eoa X1;
    public boolean Y1;
    public float Z1;
    public float a2;
    public boolean b2;
    public Bitmap c2;
    public Canvas d2;
    public ValueAnimator e2;
    public ValueAnimator f2;
    public boolean g2;

    static {
        kka kkaVar = new kka(new nw1((byte) 20), new nw1((byte) 21));
        kkaVar.c = 100.0f;
        h2 = kkaVar;
        kka kkaVar2 = new kka(new nw1((byte) 22), new nw1((byte) 23));
        kkaVar2.c = 100.0f;
        i2 = kkaVar2;
        kka kkaVar3 = new kka(new nw1((byte) 24), new nw1((byte) 25));
        kkaVar3.c = 100.0f;
        j2 = kkaVar3;
        kka kkaVar4 = new kka(new nw1((byte) 26), new nw1((byte) 27));
        kkaVar4.c = 100.0f;
        k2 = kkaVar4;
    }

    public static void D(eoa eoaVar, float f) {
        foa foaVar = eoaVar.m;
        if (foaVar == null || f != ((float) foaVar.i)) {
            eoaVar.d();
            foa foaVar2 = new foa(f);
            foaVar2.b(400.0f);
            foaVar2.a(1.0f);
            foaVar2.i = f;
            eoaVar.m = foaVar2;
            eoaVar.h();
        }
    }

    public final void B(float f) {
        D(this.V1, f * 100.0f);
    }

    public final void C(float f) {
        D(this.U1, f * 100.0f);
    }

    public final void E(float f) {
        D(this.W1, f * 100.0f);
        eoa eoaVar = this.X1;
        eoaVar.d();
        if (f == 0.0f) {
            this.T1 = 1.0f;
            return;
        }
        foa k = op1.k(1.0f, 500.0f, 0.75f);
        k.i = 100.0d;
        eoaVar.m = k;
        eoaVar.b = 100.0f;
        eoaVar.c = true;
        eoaVar.a = 4000.0f;
        eoaVar.h();
    }

    public final void F() {
        if (getMeasuredHeight() == 0 || getMeasuredWidth() == 0 || getLayout() == null) {
            return;
        }
        Bitmap bitmap = this.c2;
        if (bitmap == null || bitmap.getHeight() != getMeasuredHeight() || this.c2.getWidth() != getMeasuredWidth()) {
            Bitmap bitmap2 = this.c2;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.c2 = Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            this.d2 = new Canvas(this.c2);
        }
        this.c2.eraseColor(0);
        StaticLayout staticLayout = new StaticLayout(getTransformationMethod().getTransformation(getText(), this), getLayout().getPaint(), (int) Math.ceil(getLayout().getPaint().measureText(r4, 0, r4.length())), Layout.Alignment.ALIGN_NORMAL, getLineSpacingMultiplier(), getLineSpacingExtra(), getIncludeFontPadding());
        this.d2.save();
        this.d2.translate((getMeasuredWidth() - staticLayout.getWidth()) / 2.0f, (getMeasuredHeight() - staticLayout.getHeight()) / 2.0f);
        staticLayout.draw(this.d2);
        this.d2.restore();
        this.a2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f2 = ofFloat;
        ofFloat.addUpdateListener(new ds1(this, (byte) 15));
        this.f2.setDuration(220L);
        this.f2.start();
    }

    public float getErrorProgress() {
        return this.R1;
    }

    public float getFocusedProgress() {
        return this.Q1;
    }

    public float getSuccessProgress() {
        return this.S1;
    }

    public float getSuccessScaleProgress() {
        return this.T1;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, su3, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U1.d();
        this.V1.d();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (isFocused()) {
            return;
        }
        m();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ClipDescription primaryClipDescription;
        int i;
        if (motionEvent.getAction() == 0) {
            this.g2 = true;
            motionEvent.getX();
            motionEvent.getY();
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            mj2 mj2Var = getParent() instanceof mj2 ? (mj2) getParent() : null;
            byte b = 0;
            if (motionEvent.getAction() == 1 && this.g2) {
                if (!isFocused() || mj2Var == null) {
                    requestFocus();
                } else {
                    ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService(ClipboardManager.class);
                    if (clipboardManager == null || clipboardManager.getPrimaryClipDescription() == null || (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) == null) {
                        return false;
                    }
                    primaryClipDescription.hasMimeType("text/plain");
                    ClipData.Item itemAt = clipboardManager.getPrimaryClip().getItemAt(0);
                    try {
                        i = Integer.parseInt((itemAt == null || itemAt.getText() == null) ? "" : itemAt.getText().toString());
                    } catch (Exception unused) {
                        i = -1;
                    }
                    if (i > 0) {
                        startActionMode(new yj2(this, b));
                    }
                }
                setSelection(0);
                if (this.Y1) {
                    pm.J3(this);
                }
            }
            this.g2 = false;
        }
        return this.g2;
    }

    @Override // android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        ((ViewGroup) getParent()).invalidate();
        return super.requestFocus(i, rect);
    }

    public void setShowSoftInputOnFocusCompat(boolean z) {
        this.Y1 = z;
        setShowSoftInputOnFocus(z);
    }
}
