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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class wo2 extends EditTextBoldCursor {
    public static final f5b h2;
    public static final f5b i2;
    public static final f5b j2;
    public static final f5b k2;
    public float Q1;
    public float R1;
    public float S1;
    public float T1;
    public z8b U1;
    public z8b V1;
    public z8b W1;
    public z8b X1;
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
        f5b f5bVar = new f5b(new uz1((byte) 20), new uz1((byte) 21));
        f5bVar.c = 100.0f;
        h2 = f5bVar;
        f5b f5bVar2 = new f5b(new uz1((byte) 22), new uz1((byte) 23));
        f5bVar2.c = 100.0f;
        i2 = f5bVar2;
        f5b f5bVar3 = new f5b(new uz1((byte) 24), new uz1((byte) 25));
        f5bVar3.c = 100.0f;
        j2 = f5bVar3;
        f5b f5bVar4 = new f5b(new uz1((byte) 26), new uz1((byte) 27));
        f5bVar4.c = 100.0f;
        k2 = f5bVar4;
    }

    public static void D(z8b z8bVar, float f) {
        a9b a9bVar = z8bVar.m;
        if (a9bVar == null || f != ((float) a9bVar.i)) {
            z8bVar.d();
            a9b a9bVar2 = new a9b(f);
            a9bVar2.b(400.0f);
            a9bVar2.a(1.0f);
            a9bVar2.i = f;
            z8bVar.m = a9bVar2;
            z8bVar.h();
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
        z8b z8bVar = this.X1;
        z8bVar.d();
        if (f == 0.0f) {
            this.T1 = 1.0f;
            return;
        }
        a9b k = xr1.k(1.0f, 500.0f, 0.75f);
        k.i = 100.0d;
        z8bVar.m = k;
        z8bVar.b = 100.0f;
        z8bVar.c = true;
        z8bVar.a = 4000.0f;
        z8bVar.h();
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
        ofFloat.addUpdateListener(new vu1(this, (byte) 15));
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

    @Override // org.telegram.ui.Components.EditTextBoldCursor, s04, android.view.View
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
            jo2 jo2Var = getParent() instanceof jo2 ? (jo2) getParent() : null;
            byte b = 0;
            if (motionEvent.getAction() == 1 && this.g2) {
                if (!isFocused() || jo2Var == null) {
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
                        startActionMode(new vo2(this, b));
                    }
                }
                setSelection(0);
                if (this.Y1) {
                    an.J3(this);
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
