// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.util.Property;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class xnb extends FrameLayout implements hqb {
    public final ve1 a;
    public final p76 b;
    public int c;
    public Integer d;
    public int e;
    public int f;
    public int h;
    public boolean n;
    public CharSequence r;
    public final kqb s;
    public int w;

    public xnb(int i, kqb kqbVar, Context context) {
        super(context);
        this.c = pqb.J6;
        this.e = 10;
        this.f = 17;
        this.s = kqbVar;
        p76 p76Var = new p76(this);
        this.b = p76Var;
        ve1 ve1Var = new ve1(this, context, p76Var, kqbVar);
        this.a = ve1Var;
        ve1Var.setTextSize(1, 14.0f);
        ve1Var.setGravity(sc6.a0 ? 5 : 3);
        ve1Var.setPadding(0, gl.M(10.0f), 0, gl.M(17.0f));
        ve1Var.setMovementMethod(LinkMovementMethod.getInstance());
        int i2 = pqb.B6;
        nrb.X(ve1Var, i2, kqbVar);
        int v0 = pqb.v0(i2, kqbVar);
        this.w = v0;
        ve1Var.setEmojiColor(v0);
        nrb.G(ve1Var, this.c, kqbVar);
        ve1Var.setImportantForAccessibility(2);
        float f = i;
        addView(ve1Var, que.d(-1, -2.0f, (sc6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        this.n = sc6.a0;
        setWillNotDraw(false);
    }

    public final void c(ArrayList arrayList, boolean z) {
        ve1 ve1Var = this.a;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(ve1Var, (Property<ve1, Float>) View.ALPHA, z ? 1.0f : 0.5f));
        } else {
            ve1Var.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public int getFixedSize() {
        return this.h;
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public s76 getTextView() {
        return this.a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        p76 p76Var = this.b;
        if (p76Var != null) {
            canvas.save();
            ve1 ve1Var = this.a;
            canvas.translate(ve1Var.getLeft(), ve1Var.getTop());
            if (p76Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(TextView.class.getName());
        accessibilityNodeInfo.setText(this.r);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.h;
        if (i3 == -1) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), TLObject.FLAG_30);
        } else if (i3 != 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(this.h), TLObject.FLAG_30));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        }
    }

    public void setBottomPadding(int i) {
        this.f = i;
    }

    public void setFixedSize(int i) {
        this.h = i;
    }

    public void setLinkTextColorKey(int i) {
        this.c = i;
    }

    public void setLinkTextRippleColor(Integer num) {
        this.d = num;
    }

    public void setText(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.r)) {
            return;
        }
        this.r = charSequence;
        ve1 ve1Var = this.a;
        if (charSequence == null) {
            ve1Var.setPadding(0, gl.M(2.0f), 0, 0);
        } else {
            ve1Var.setPadding(0, gl.M(this.e), 0, gl.M(this.f));
        }
        SpannableString spannableString = null;
        if (charSequence != null) {
            int length = charSequence.length();
            for (int i = 0; i < length - 1; i++) {
                if (charSequence.charAt(i) == '\n') {
                    int i2 = i + 1;
                    if (charSequence.charAt(i2) == '\n') {
                        if (spannableString == null) {
                            spannableString = new SpannableString(charSequence);
                        }
                        spannableString.setSpan(new AbsoluteSizeSpan(10, true), i2, i + 2, 33);
                    }
                }
            }
        }
        if (spannableString != null) {
            charSequence = spannableString;
        }
        ve1Var.setText(charSequence);
    }

    public void setTextColor(int i) {
        ve1 ve1Var = this.a;
        ColorStateList linkTextColors = ve1Var.getLinkTextColors();
        mrb mrbVar = nrb.a;
        ve1Var.setTag(R.id.theme_bind, null);
        nrb.G(ve1Var, this.c, this.s);
        if (linkTextColors != null) {
            ve1Var.setLinkTextColor(linkTextColors);
        }
        ve1Var.setTextColor(i);
    }

    public void setTextColorByKey(int i) {
        kqb kqbVar = this.s;
        ve1 ve1Var = this.a;
        nrb.X(ve1Var, i, kqbVar);
        ve1Var.setTag(Integer.valueOf(i));
    }

    public void setTextGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTopPadding(int i) {
        this.e = i;
    }

    public void updateColors() {
        try {
            int v0 = pqb.v0(pqb.B6, this.s);
            ve1 ve1Var = this.a;
            if (ve1Var == null || v0 == this.w) {
                return;
            }
            this.w = v0;
            ve1Var.setEmojiColor(v0);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public void a() {
    }

    public void b() {
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public xnb(Context context, kqb kqbVar) {
        this(24, kqbVar, context);
    }

    public xnb(Context context) {
        this(24, null, context);
    }
}
