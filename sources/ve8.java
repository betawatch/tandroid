// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.util.Property;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.security.KeyStoreException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class ve8 extends FrameLayout implements m28 {
    public static final int[] m0 = {R.id.passcode_btn_0, R.id.passcode_btn_1, R.id.passcode_btn_2, R.id.passcode_btn_3, R.id.passcode_btn_4, R.id.passcode_btn_5, R.id.passcode_btn_6, R.id.passcode_btn_7, R.id.passcode_btn_8, R.id.passcode_btn_9, R.id.passcode_btn_backspace, R.id.passcode_btn_fingerprint};
    public final ImageView H;
    public final ImageView I;
    public final View J;
    public int K;
    public final za5 L;
    public final go0 M;
    public Bitmap N;
    public Canvas O;
    public int P;
    public final ti9 Q;
    public final Rect R;
    public te8 S;
    public boolean T;
    public AnimatorSet U;
    public AnimatorSet V;
    public ValueAnimator W;
    public Drawable a;
    public a8b a0;
    public final FrameLayout b;
    public final LinkedList b0;
    public final TextView c;
    public final LinkedList c0;
    public final FrameLayout d;
    public final ArrayList d0;
    public final b6 e;
    public float e0;
    public final ArrayList f;
    public int f0;
    public final mj7 g0;
    public final FrameLayout h;
    public int h0;
    public ia6 i0;
    public boolean j0;
    public ValueAnimator k0;
    public final int[] l0;
    public final se8 n;
    public final EditTextBoldCursor r;
    public final qe8 s;
    public final qfa w;
    public final TextView x;
    public final TextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ve8(Context context) {
        super(context);
        int i;
        String M0 = oo6.M0(2131743299, null);
        int i2 = 0;
        this.K = 0;
        za5 za5Var = new za5();
        this.L = za5Var;
        go0 go0Var = new go0(za5Var, za5Var, za5Var);
        this.M = go0Var;
        cp9 cp9Var = new cp9(0, false);
        this.R = new Rect();
        this.b0 = new LinkedList();
        this.c0 = new LinkedList();
        this.d0 = new ArrayList();
        this.f0 = -12;
        this.g0 = new mj7(this, (byte) 6);
        final byte b = 1;
        this.j0 = true;
        this.l0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        qfa qfaVar = new qfa(this, context);
        this.w = qfaVar;
        qfaVar.setWillNotDraw(false);
        addView(qfaVar, hyg.c(-1.0f, -1));
        go0Var.h = new tne(qfaVar);
        go0Var.i = qfaVar;
        go0Var.g = cp9Var;
        ti9 ti9Var = new ti9(context);
        this.Q = ti9Var;
        ti9Var.f(R.raw.passcode_lock, 58, 58, null);
        ti9Var.setAutoRepeat(false);
        addView(ti9Var, hyg.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        qfaVar.addView(frameLayout, hyg.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(an.o());
        textView.setAlpha(0.0f);
        TextView m = g09.m(frameLayout, textView, hyg.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = m;
        m.setTextColor(-1);
        m.setTextSize(1, 15.0f);
        m.setGravity(1);
        m.setVisibility(4);
        qfaVar.addView(m, hyg.e(-2, -2, 17));
        qe8 qe8Var = new qe8(this, context);
        this.s = qe8Var;
        frameLayout.addView(qe8Var, hyg.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.r = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 36.0f);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setGravity(1);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setCursorColor(-1);
        editTextBoldCursor.setCursorSize(an.M(32.0f));
        frameLayout.addView(editTextBoldCursor, hyg.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 19));
        editTextBoldCursor.addTextChangedListener(new gs6(this, (byte) 8));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new ge8((byte) 1));
        ImageView imageView = new ImageView(context);
        this.H = imageView;
        imageView.setImageResource(R.drawable.passcode_check);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setBackgroundResource(R.drawable.bar_selector_lock);
        frameLayout.addView(imageView, hyg.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView.setContentDescription(oo6.M0(2131751277, null));
        final Object[] objArr = 0 == true ? 1 : 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: ke8
            public final /* synthetic */ ve8 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v35, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r2v32, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v4, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v6 */
            /* JADX WARN: Type inference failed for: r3v7, types: [int] */
            /* JADX WARN: Type inference failed for: r3v9 */
            /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List] */
            /* JADX WARN: Type inference failed for: r7v13 */
            /* JADX WARN: Type inference failed for: r7v14 */
            /* JADX WARN: Type inference failed for: r7v4 */
            /* JADX WARN: Type inference failed for: r7v5, types: [int] */
            /* JADX WARN: Type inference failed for: r7v6 */
            /* JADX WARN: Type inference failed for: r7v7, types: [int] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkedList linkedList;
                ve8 ve8Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b2 = objArr;
                ve8 ve8Var2 = this.b;
                switch (b2) {
                    case 0:
                        ve8Var2.n(false);
                        break;
                    case 1:
                        ve8Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = ve8Var2.c0;
                        LinkedList linkedList5 = ve8Var2.b0;
                        qe8 qe8Var2 = ve8Var2.s;
                        if (ve8Var2.j0 && !ve8Var2.T) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    ve8Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) qe8Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) qe8Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) qe8Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            qe8Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            lk4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int i6 = 1;
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i7 = length;
                                        while (i7 < i5) {
                                            TextView textView2 = (TextView) arrayList2.get(i7);
                                            ve8 ve8Var3 = ve8Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = qe8Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, fArr5));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i7);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr6 = new float[i3];
                                                fArr6[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property4, fArr6));
                                                float[] fArr7 = new float[i3];
                                                fArr7[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, fArr7));
                                                float[] fArr8 = new float[i3];
                                                fArr8[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property2, fArr8));
                                                float[] fArr9 = new float[i3];
                                                fArr9[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property, fArr9));
                                                float c = qe8Var2.c(i7);
                                                i4 = i7;
                                                float[] fArr10 = new float[i3];
                                                fArr10[0] = c;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            ve8Var2 = ve8Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), (Property<TextView, Float>) property5, qe8Var2.c(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), (Property<TextView, Float>) property5, qe8Var2.c(i8)));
                                        }
                                        yh0 yh0Var = (yh0) qe8Var2.f;
                                        if (yh0Var != null) {
                                            an.r(yh0Var);
                                            qe8Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) qe8Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        qe8Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) qe8Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) qe8Var2.e).addListener(new pe8(qe8Var2, (byte) 1));
                                        ((AnimatorSet) qe8Var2.e).start();
                                        ((ve8) qe8Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            ve8 ve8Var4 = ve8Var;
                            if (intValue != 11) {
                                Drawable drawable = ve8Var4.a;
                                if (drawable instanceof lu7) {
                                    lu7 lu7Var = (lu7) drawable;
                                    lu7Var.A = null;
                                    lu7Var.A();
                                    float f = lu7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            lu7Var.z();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        lu7Var.y(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            ve8Var4.a(lu7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new k47((Object) ve8Var4, z3, (Object) lu7Var, (byte) 7));
                                            ?? r2 = linkedList;
                                            r2.offer(Boolean.valueOf(z3));
                                            ?? arrayList4 = new ArrayList();
                                            ?? arrayList5 = new ArrayList();
                                            for (?? r7 = z; r7 < r3.size(); r7++) {
                                                Runnable runnable = (Runnable) r3.get(r7);
                                                Boolean bool = (Boolean) r2.get(r7);
                                                if (bool != null && bool.booleanValue() != z3) {
                                                    arrayList4.add(runnable);
                                                    arrayList5.add(Integer.valueOf((int) r7));
                                                }
                                            }
                                            int size = arrayList4.size();
                                            for (?? r72 = z; r72 < size; r72++) {
                                                r3.remove((Runnable) arrayList4.get(r72));
                                            }
                                            Collections.sort(arrayList5, new ev7((byte) 5));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) qe8Var2.d).length() == 4) {
                                ve8Var4.n(z);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.I = imageView2;
        imageView2.setImageResource(R.drawable.fingerprint);
        imageView2.setScaleType(scaleType);
        imageView2.setBackgroundResource(R.drawable.bar_selector_lock);
        frameLayout.addView(imageView2, hyg.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView2.setContentDescription(oo6.M0(2131754877, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: ke8
            public final /* synthetic */ ve8 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v35, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r2v32, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v4, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v6 */
            /* JADX WARN: Type inference failed for: r3v7, types: [int] */
            /* JADX WARN: Type inference failed for: r3v9 */
            /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List] */
            /* JADX WARN: Type inference failed for: r7v13 */
            /* JADX WARN: Type inference failed for: r7v14 */
            /* JADX WARN: Type inference failed for: r7v4 */
            /* JADX WARN: Type inference failed for: r7v5, types: [int] */
            /* JADX WARN: Type inference failed for: r7v6 */
            /* JADX WARN: Type inference failed for: r7v7, types: [int] */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkedList linkedList;
                ve8 ve8Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                int i4;
                boolean z3;
                boolean z4;
                byte b2 = b;
                ve8 ve8Var2 = this.b;
                switch (b2) {
                    case 0:
                        ve8Var2.n(false);
                        break;
                    case 1:
                        ve8Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = ve8Var2.c0;
                        LinkedList linkedList5 = ve8Var2.b0;
                        qe8 qe8Var2 = ve8Var2.s;
                        if (ve8Var2.j0 && !ve8Var2.T) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            int i5 = 4;
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    qe8Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    ve8Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) qe8Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    ArrayList arrayList2 = (ArrayList) qe8Var2.b;
                                    z = false;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) qe8Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            qe8Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            lk4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int i6 = 1;
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i7 = length;
                                        while (i7 < i5) {
                                            TextView textView2 = (TextView) arrayList2.get(i7);
                                            ve8 ve8Var3 = ve8Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = qe8Var2.c(i7);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, fArr5));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = i6;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i7);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr6 = new float[i3];
                                                fArr6[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property4, fArr6));
                                                float[] fArr7 = new float[i3];
                                                fArr7[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, fArr7));
                                                float[] fArr8 = new float[i3];
                                                fArr8[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property2, fArr8));
                                                float[] fArr9 = new float[i3];
                                                fArr9[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property, fArr9));
                                                float c = qe8Var2.c(i7);
                                                i4 = i7;
                                                float[] fArr10 = new float[i3];
                                                fArr10[0] = c;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr10));
                                            } else {
                                                i4 = i7;
                                            }
                                            i7 = i4 + 1;
                                            linkedList5 = linkedList3;
                                            ve8Var2 = ve8Var3;
                                            i5 = 4;
                                            i6 = 1;
                                        }
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i8 = 0; i8 < length; i8++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), (Property<TextView, Float>) property5, qe8Var2.c(i8)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), (Property<TextView, Float>) property5, qe8Var2.c(i8)));
                                        }
                                        yh0 yh0Var = (yh0) qe8Var2.f;
                                        if (yh0Var != null) {
                                            an.r(yh0Var);
                                            qe8Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) qe8Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        qe8Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) qe8Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) qe8Var2.e).addListener(new pe8(qe8Var2, (byte) 1));
                                        ((AnimatorSet) qe8Var2.e).start();
                                        ((ve8) qe8Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    ve8Var = ve8Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            ve8 ve8Var4 = ve8Var;
                            if (intValue != 11) {
                                Drawable drawable = ve8Var4.a;
                                if (drawable instanceof lu7) {
                                    lu7 lu7Var = (lu7) drawable;
                                    lu7Var.A = null;
                                    lu7Var.A();
                                    float f = lu7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            lu7Var.z();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        lu7Var.y(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            ve8Var4.a(lu7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new k47((Object) ve8Var4, z3, (Object) lu7Var, (byte) 7));
                                            ?? r2 = linkedList;
                                            r2.offer(Boolean.valueOf(z3));
                                            ?? arrayList4 = new ArrayList();
                                            ?? arrayList5 = new ArrayList();
                                            for (?? r7 = z; r7 < r3.size(); r7++) {
                                                Runnable runnable = (Runnable) r3.get(r7);
                                                Boolean bool = (Boolean) r2.get(r7);
                                                if (bool != null && bool.booleanValue() != z3) {
                                                    arrayList4.add(runnable);
                                                    arrayList5.add(Integer.valueOf((int) r7));
                                                }
                                            }
                                            int size = arrayList4.size();
                                            for (?? r72 = z; r72 < size; r72++) {
                                                r3.remove((Runnable) arrayList4.get(r72));
                                            }
                                            Collections.sort(arrayList5, new ev7((byte) 5));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) qe8Var2.d).length() == 4) {
                                ve8Var4.n(z);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        View view = new View(context);
        this.J = view;
        view.setBackgroundColor(822083583);
        frameLayout.addView(view, hyg.a(-1.0f, 1.0f / an.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        qfaVar.addView(frameLayout2, hyg.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 23);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, hyg.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, hyg.e(-2, -2, 49));
        TextView k = dd9.k(context, 1, 15.0f);
        k.setTypeface(an.o());
        k.setTextColor(-1);
        k.setText(M0);
        TextView m2 = g09.m(frameLayout3, k, hyg.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = m2;
        m2.setTextSize(1, 14.0f);
        m2.setTextColor(-1);
        m2.setText((CharSequence) null);
        frameLayout3.addView(m2, hyg.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            se8 se8Var = new se8(context);
            y4h.b(se8Var, 0.15f, 1.5f);
            se8Var.setTag(Integer.valueOf(i2));
            int[] iArr = m0;
            if (i2 == 11) {
                se8Var.setBackground(f(se8Var));
                int M = an.M(30.0f);
                se8Var.setForeground(fqd.h0(M, M, M, M, 0, 654311423, 654311423));
                se8Var.setImage(R.drawable.filled_clear);
                se8Var.setOnLongClickListener(new yu(this, (byte) 8));
                se8Var.setContentDescription(oo6.M0(2131754916, null));
                se8Var.setNextFocusForwardId(R.id.passcode_btn_0);
                se8Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
            } else if (i2 == 10) {
                this.n = se8Var;
                se8Var.setBackground(f(se8Var));
                int M2 = an.M(30.0f);
                se8Var.setForeground(fqd.h0(M2, M2, M2, M2, 0, 654311423, 654311423));
                se8Var.setContentDescription(oo6.M0(2131754877, null));
                se8Var.setImage(R.drawable.fingerprint);
                se8Var.setNextFocusForwardId(R.id.passcode_btn_1);
                se8Var.setAccessibilityTraversalBefore(R.id.passcode_btn_1);
            } else {
                se8Var.setBackground(f(se8Var));
                int M3 = an.M(30.0f);
                se8Var.setForeground(fqd.h0(M3, M3, M3, M3, 0, 654311423, 654311423));
                se8Var.setContentDescription(i2 + "");
                se8Var.setNum(i2);
                if (i2 == 0) {
                    se8Var.setNextFocusForwardId(R.id.passcode_btn_backspace);
                    se8Var.setAccessibilityTraversalBefore(R.id.passcode_btn_backspace);
                } else if (i2 != 9) {
                    int i3 = iArr[i2 + 1];
                    se8Var.setNextFocusForwardId(i3);
                    se8Var.setAccessibilityTraversalBefore(i3);
                } else if (g()) {
                    se8Var.setNextFocusForwardId(R.id.passcode_btn_fingerprint);
                    se8Var.setAccessibilityTraversalBefore(R.id.passcode_btn_fingerprint);
                } else {
                    se8Var.setNextFocusForwardId(R.id.passcode_btn_0);
                    se8Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
                }
            }
            se8Var.setId(iArr[i2]);
            final byte b2 = 2;
            se8Var.setOnClickListener(new View.OnClickListener(this) { // from class: ke8
                public final /* synthetic */ ve8 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v35, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r2v32, types: [java.util.LinkedList] */
                /* JADX WARN: Type inference failed for: r3v4, types: [java.util.LinkedList] */
                /* JADX WARN: Type inference failed for: r3v6 */
                /* JADX WARN: Type inference failed for: r3v7, types: [int] */
                /* JADX WARN: Type inference failed for: r3v9 */
                /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List] */
                /* JADX WARN: Type inference failed for: r7v13 */
                /* JADX WARN: Type inference failed for: r7v14 */
                /* JADX WARN: Type inference failed for: r7v4 */
                /* JADX WARN: Type inference failed for: r7v5, types: [int] */
                /* JADX WARN: Type inference failed for: r7v6 */
                /* JADX WARN: Type inference failed for: r7v7, types: [int] */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LinkedList linkedList;
                    ve8 ve8Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    int i4;
                    boolean z3;
                    boolean z4;
                    byte b22 = b2;
                    ve8 ve8Var2 = this.b;
                    switch (b22) {
                        case 0:
                            ve8Var2.n(false);
                            break;
                        case 1:
                            ve8Var2.b();
                            break;
                        default:
                            LinkedList linkedList4 = ve8Var2.c0;
                            LinkedList linkedList5 = ve8Var2.b0;
                            qe8 qe8Var2 = ve8Var2.s;
                            if (ve8Var2.j0 && !ve8Var2.T) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                int i5 = 4;
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qe8Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qe8Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qe8Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qe8Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qe8Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qe8Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qe8Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qe8Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qe8Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        qe8Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        ve8Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) qe8Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        ArrayList arrayList2 = (ArrayList) qe8Var2.b;
                                        z = false;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) qe8Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            ve8Var = ve8Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                qe8Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                lk4.g(e, true);
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            int i6 = 1;
                                            int length = sb.length() - 1;
                                            if (length != 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            linkedList = linkedList4;
                                            int i7 = length;
                                            while (i7 < i5) {
                                                TextView textView2 = (TextView) arrayList2.get(i7);
                                                ve8 ve8Var3 = ve8Var2;
                                                if (textView2.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = i6;
                                                    float[] fArr = new float[i32];
                                                    fArr[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, fArr));
                                                    float[] fArr2 = new float[i32];
                                                    fArr2[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, fArr2));
                                                    float[] fArr3 = new float[i32];
                                                    fArr3[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, fArr3));
                                                    float[] fArr4 = new float[i32];
                                                    fArr4[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, fArr4));
                                                    float[] fArr5 = new float[i32];
                                                    fArr5[0] = qe8Var2.c(i7);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, fArr5));
                                                } else {
                                                    linkedList3 = linkedList5;
                                                    i32 = i6;
                                                }
                                                TextView textView3 = (TextView) arrayList.get(i7);
                                                if (textView3.getAlpha() != 0.0f) {
                                                    float[] fArr6 = new float[i32];
                                                    fArr6[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property4, fArr6));
                                                    float[] fArr7 = new float[i32];
                                                    fArr7[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, fArr7));
                                                    float[] fArr8 = new float[i32];
                                                    fArr8[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property2, fArr8));
                                                    float[] fArr9 = new float[i32];
                                                    fArr9[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property, fArr9));
                                                    float c = qe8Var2.c(i7);
                                                    i4 = i7;
                                                    float[] fArr10 = new float[i32];
                                                    fArr10[0] = c;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr10));
                                                } else {
                                                    i4 = i7;
                                                }
                                                i7 = i4 + 1;
                                                linkedList5 = linkedList3;
                                                ve8Var2 = ve8Var3;
                                                i5 = 4;
                                                i6 = 1;
                                            }
                                            ve8Var = ve8Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i8 = 0; i8 < length; i8++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i8), (Property<TextView, Float>) property5, qe8Var2.c(i8)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i8), (Property<TextView, Float>) property5, qe8Var2.c(i8)));
                                            }
                                            yh0 yh0Var = (yh0) qe8Var2.f;
                                            if (yh0Var != null) {
                                                an.r(yh0Var);
                                                qe8Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) qe8Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            qe8Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) qe8Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) qe8Var2.e).addListener(new pe8(qe8Var2, (byte) 1));
                                            ((AnimatorSet) qe8Var2.e).start();
                                            ((ve8) qe8Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        ve8Var = ve8Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                ve8 ve8Var4 = ve8Var;
                                if (intValue != 11) {
                                    Drawable drawable = ve8Var4.a;
                                    if (drawable instanceof lu7) {
                                        lu7 lu7Var = (lu7) drawable;
                                        lu7Var.A = null;
                                        lu7Var.A();
                                        float f = lu7Var.f;
                                        if (intValue == 10) {
                                            if (z2) {
                                                lu7Var.z();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            lu7Var.y(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                ve8Var4.a(lu7Var);
                                            } else {
                                                ?? r3 = linkedList2;
                                                r3.offer(new k47((Object) ve8Var4, z3, (Object) lu7Var, (byte) 7));
                                                ?? r2 = linkedList;
                                                r2.offer(Boolean.valueOf(z3));
                                                ?? arrayList4 = new ArrayList();
                                                ?? arrayList5 = new ArrayList();
                                                for (?? r7 = z; r7 < r3.size(); r7++) {
                                                    Runnable runnable = (Runnable) r3.get(r7);
                                                    Boolean bool = (Boolean) r2.get(r7);
                                                    if (bool != null && bool.booleanValue() != z3) {
                                                        arrayList4.add(runnable);
                                                        arrayList5.add(Integer.valueOf((int) r7));
                                                    }
                                                }
                                                int size = arrayList4.size();
                                                for (?? r72 = z; r72 < size; r72++) {
                                                    r3.remove((Runnable) arrayList4.get(r72));
                                                }
                                                Collections.sort(arrayList5, new ev7((byte) 5));
                                                int size2 = arrayList5.size();
                                                for (?? r32 = z; r32 < size2; r32++) {
                                                    r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) qe8Var2.d).length() == 4) {
                                    ve8Var4.n(z);
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.f.add(se8Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), hyg.e(60, 60, 51));
        }
        c();
    }

    public final void a(lu7 lu7Var) {
        a8b a8bVar = this.a0;
        if (a8bVar != null && a8bVar.f) {
            a8bVar.d();
        }
        lt4 lt4Var = new lt4(0.0f);
        lu7Var.A = new yb8(lt4Var, (byte) 3);
        lu7Var.A();
        a8b a8bVar2 = new a8b(lt4Var);
        a8bVar2.m = wr1.k(100.0f, 300.0f, 1.0f);
        this.a0 = a8bVar2;
        a8bVar2.a(new r41(this, lu7Var, (byte) 4));
        this.a0.b(new y30(lu7Var, (byte) 9));
        this.a0.h();
    }

    public final void b() {
        Activity X;
        xe8 xe8Var;
        if (this.T || (X = an.X(getContext())) == null || this.n.getVisibility() != 0 || a.x) {
            return;
        }
        byte b = 1;
        if (X instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) X;
            ArrayList arrayList = launchActivity.D0;
            if (!arrayList.isEmpty() || (xe8Var = launchActivity.C0) == null) {
                if (w50.g(1, arrayList) != this) {
                    return;
                }
            } else if (this != xe8Var.b) {
                return;
            }
        }
        try {
            if (new xl0(new wl0(getContext(), (byte) 0)).a(15) == 0 && tsg.d() && !tsg.a()) {
                h3a h3aVar = new h3a(LaunchActivity.N1, te.k(getContext()), new mr0(this, b));
                am0 am0Var = new am0();
                am0Var.a = oo6.M0(2131743299, null);
                am0Var.c = oo6.M0(2131743241, null);
                am0Var.d = (byte) 15;
                h3aVar.u(am0Var.a(), null);
                o(false);
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void c() {
        boolean g = g();
        int i = g ? 0 : 8;
        se8 se8Var = this.n;
        se8Var.setVisibility(i);
        if (pwa.p == 1) {
            this.I.setVisibility(se8Var.getVisibility());
        }
        this.c.setText(oo6.M0(pwa.p == 1 ? 2131751039 : g ? 2131751040 : 2131751041, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > pwa.s) {
            long j = pwa.r - (elapsedRealtime - pwa.s);
            pwa.r = j;
            if (j < 0) {
                pwa.r = 0L;
            }
        }
        pwa.s = elapsedRealtime;
        pwa.z();
        long j2 = pwa.r;
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        mj7 mj7Var = this.g0;
        TextView textView = this.y;
        if (j2 <= 0) {
            an.r(mj7Var);
            if (textView.getVisibility() == 0) {
                textView.setVisibility(4);
                frameLayout.setVisibility(0);
                o(true);
                if (pwa.p == 1) {
                    an.J3(editTextBoldCursor);
                    return;
                }
                return;
            }
            return;
        }
        int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
        if (max != this.h0) {
            textView.setText(oo6.a0(null, null, 2131743484, oo6.G(max, "Seconds", new Object[0])));
            this.h0 = max;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            frameLayout.setVisibility(4);
            o(false);
            an.x1(editTextBoldCursor);
        }
        an.r(mj7Var);
        an.i3(mj7Var, 100L);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.S1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && pwa.v) {
                b();
                return;
            }
            return;
        }
        if (i != q28.q0 || objArr[0] == this) {
            return;
        }
        setVisibility(8);
        j();
    }

    public final void e() {
        qe8 qe8Var = this.s;
        boolean z = qe8Var == null || ((StringBuilder) qe8Var.d).length() > 0;
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
            g09.u(frameLayout.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f), c93.h, 320L);
        }
    }

    public final ue8 f(se8 se8Var) {
        jo0 jo0Var = new jo0(null);
        jo0Var.e = new le8((byte) 0);
        if (Build.VERSION.SDK_INT < 29) {
            jo0Var.f(1308622847, 1308622847);
            jo0Var.e(452984831, 452984831);
            float O = an.O(1.0f);
            float O2 = an.O(0.6666667f);
            jo0Var.f = O;
            jo0Var.h = O2;
        }
        eo0 c = this.M.c(se8Var, jo0Var, true);
        c.s(an.M(30.0f));
        return new ue8(c);
    }

    public final boolean g() {
        if (an.X(getContext()) != null && pwa.B) {
            try {
                Context context = a.b;
                if (sq4.b(context) && sq4.a(context) && tsg.d()) {
                    if (!tsg.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                lk4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        ia6 ia6Var = this.i0;
        if (ia6Var == null || !ia6Var.c()) {
            return true;
        }
        an.x1(this.r);
        return false;
    }

    public final void k() {
        an.r(this.g0);
    }

    public final void l() {
        if (this.T) {
            return;
        }
        d();
        if (this.y.getVisibility() != 0) {
            if (pwa.p == 1) {
                EditTextBoldCursor editTextBoldCursor = this.r;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    an.J3(editTextBoldCursor);
                }
                an.i3(new ie8(this, (byte) 0), 200L);
            }
            b();
        }
    }

    public final void m(boolean z, int i, int i2, fc6 fc6Var) {
        View currentFocus;
        boolean z2;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.T = false;
        }
        c();
        d();
        Activity X = an.X(getContext());
        int i5 = pwa.p;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                an.J3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            an.x1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = fqd.q0() instanceof lu7;
        qfa qfaVar = this.w;
        if (z3) {
            z2 = !fqd.I.o();
            this.a = fqd.q0();
            qfaVar.setBackgroundColor(-1090519040);
        } else {
            if (!fqd.V || "CJz3BZ6YGEYBAAAABboWp6SAv04".equals(fqd.I0()) || "qeZWES8rGVIEAAAARfWlK1lnfiI".equals(fqd.I0())) {
                if (!"d".equals(fqd.I0())) {
                    String I0 = fqd.I0();
                    if (!fqd.g0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(I0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(I0)) {
                        Drawable q0 = fqd.q0();
                        this.a = q0;
                        if (q0 instanceof pg0) {
                            qfaVar.setBackgroundColor(570425344);
                        } else if (q0 != null) {
                            qfaVar.setBackgroundColor(-1090519040);
                        } else {
                            qfaVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                qfaVar.setBackgroundColor(-11436898);
            } else {
                aqd aqdVar = fqd.I.m0;
                pg0 pg0Var = (aqdVar == null || (i3 = aqdVar.d) == 0 || (i4 = aqdVar.e) == 0) ? null : new pg0(pg0.c(aqdVar.h), new int[]{i3, i4});
                this.a = pg0Var;
                if (pg0Var == null) {
                    this.a = fqd.q0();
                }
                if (this.a instanceof pg0) {
                    qfaVar.setBackgroundColor(570425344);
                } else {
                    qfaVar.setBackgroundColor(-1090519040);
                }
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof lu7) {
            lu7 lu7Var = (lu7) drawable;
            int[] iArr = lu7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = fqd.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new lu7(false, iArr[0], iArr[1], iArr[2], iArr[3]);
            if (lu7Var.t == null || lu7Var.s >= 0) {
                qfaVar.setBackgroundColor(570425344);
            } else {
                qfaVar.setBackgroundColor(2130706432);
            }
            ((lu7) this.a).t(qfaVar);
        }
        this.x.setText(oo6.M0(2131754185, null));
        int i7 = pwa.p;
        ImageView imageView = this.I;
        ImageView imageView2 = this.H;
        b6 b6Var = this.e;
        qe8 qe8Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            qe8Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(q28.M1);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            qe8Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        qe8Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new oe8(this, i, i2, fc6Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.e0 = 1.0f;
            h(1.0f);
            ti9 ti9Var = this.Q;
            ti9Var.setScaleX(1.0f);
            ti9Var.setScaleY(1.0f);
            ti9Var.i();
            ti9Var.getAnimatedDrawable().J(38, false, false);
            if (fc6Var != null) {
                fc6Var.run();
            }
        }
        setOnTouchListener(new p72((byte) 11));
    }

    public final void n(boolean z) {
        if (this.T || getVisibility() != 0) {
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.r;
        byte b = 1;
        if (!z) {
            if (pwa.r > 0) {
                return;
            }
            int i = pwa.p;
            qe8 qe8Var = this.s;
            String sb = i == 0 ? ((StringBuilder) qe8Var.d).toString() : i == 1 ? editTextBoldCursor.getText().toString() : "";
            int length = sb.length();
            FrameLayout frameLayout = this.b;
            oz0 oz0Var = oz0.s;
            if (length == 0) {
                oz0Var.a();
                int i2 = -this.f0;
                this.f0 = i2;
                an.F3(i2, frameLayout, null);
                return;
            }
            if (!pwa.g(sb)) {
                pwa.r();
                if (pwa.r > 0) {
                    d();
                }
                editTextBoldCursor.setText("");
                qe8Var.b(true);
                oz0Var.a();
                int i3 = -this.f0;
                this.f0 = i3;
                an.F3(i3, frameLayout, null);
                Drawable drawable = this.a;
                if (drawable instanceof lu7) {
                    lu7 lu7Var = (lu7) drawable;
                    LinkedList linkedList = this.b0;
                    linkedList.clear();
                    LinkedList linkedList2 = this.c0;
                    linkedList2.clear();
                    a8b a8bVar = this.a0;
                    if (a8bVar == null || !a8bVar.f) {
                        lu7Var.p(true);
                        return;
                    } else {
                        linkedList.offer(new ju7(lu7Var, (byte) 2));
                        linkedList2.offer(Boolean.FALSE);
                        return;
                    }
                }
                return;
            }
        }
        this.T = true;
        k();
        pwa.t = 0;
        editTextBoldCursor.clearFocus();
        an.x1(editTextBoldCursor);
        if (tsg.d() && tsg.a()) {
            try {
                tsg.c().deleteEntry("tmessages_passcode");
            } catch (KeyStoreException e) {
                lk4.g(e, true);
            }
            tsg.c = null;
            tsg.b(false);
        }
        pwa.v = false;
        pwa.z();
        q28.e().k(q28.p0, new Object[0]);
        setOnTouchListener(null);
        te8 te8Var = this.S;
        if (te8Var != null) {
            te8Var.b(this);
        }
        AnimatorSet animatorSet = this.U;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.U = null;
        }
        AnimatorSet animatorSet2 = this.V;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
            this.V = null;
        }
        ti9 ti9Var = this.Q;
        ti9Var.getAnimatedDrawable().L(71);
        ti9Var.getAnimatedDrawable().J(37, false, false);
        ti9Var.d();
        an.h3(new ie8(this, b));
    }

    public final void o(boolean z) {
        ValueAnimator valueAnimator = this.k0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.j0 = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e.getAlpha(), z ? 1.0f : 0.0f);
        this.k0 = ofFloat;
        ofFloat.addUpdateListener(new je8(this, (byte) 1));
        this.k0.addListener(new op4((byte) 18, this, z));
        this.k0.setInterpolator(c93.h);
        this.k0.setDuration(320L);
        this.k0.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q28.e().b(this, q28.S1);
        q28.e().b(this, q28.q0);
        if (this.i0 == null && (getParent() instanceof View)) {
            this.i0 = new ia6((View) getParent(), false, new sh7(this, (byte) 10));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.T = true;
        AnimatorSet animatorSet = this.U;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.V;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        ValueAnimator valueAnimator = this.W;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.W.cancel();
            this.W = null;
        }
        q28.e().n(this, q28.S1);
        q28.e().n(this, q28.q0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View rootView = getRootView();
        int height = (rootView.getHeight() - an.m) - an.s1(rootView);
        Rect rect = this.R;
        getWindowVisibleDisplayFrame(rect);
        this.K = height - (rect.bottom - rect.top);
        if (pwa.p == 1 && (an.S1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            int intValue = frameLayout.getTag() != null ? ((Integer) frameLayout.getTag()).intValue() : 0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((intValue + layoutParams.height) - (this.K / 2)) - an.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.l0;
        textView.getLocationInWindow(iArr);
        boolean S1 = an.S1();
        ti9 ti9Var = this.Q;
        if (S1 || getContext().getResources().getConfiguration().orientation != 2) {
            int M = iArr[1] - an.M(100.0f);
            this.P = M;
            ti9Var.setTranslationY(M);
        } else {
            int M2 = iArr[1] - an.M(100.0f);
            this.P = M2;
            ti9Var.setTranslationY(M2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        float f2;
        float f3;
        int size = View.MeasureSpec.getSize(i);
        int i4 = an.q.y;
        int M = an.M(28.0f);
        int M2 = an.M(16.0f);
        int M3 = an.M(60.0f);
        boolean z = !an.S1() && getContext().getResources().getConfiguration().orientation == 2;
        View view = this.J;
        if (view != null) {
            view.setVisibility(pwa.p == 1 ? 0 : 8);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        ti9 ti9Var = this.Q;
        if (z) {
            if (pwa.p == 0) {
                f2 = 29.0f;
                f3 = size / 2.0f;
            } else {
                f2 = 29.0f;
                f3 = size;
            }
            ti9Var.setTranslationX((f3 / 2.0f) - an.M(f2));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams.width = pwa.p == 0 ? size / 2 : size;
            layoutParams.height = an.M(180.0f);
            layoutParams.topMargin = g09.E(140.0f, i4, 2) + (pwa.p == 0 ? an.M(40.0f) : 0);
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i4;
            int i5 = size / 2;
            layoutParams2.leftMargin = i5;
            layoutParams2.topMargin = an.m;
            layoutParams2.width = i5;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + an.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            ti9Var.setTranslationX((size / 2.0f) - an.M(29.0f));
            int i6 = an.m;
            if (an.S1()) {
                if (size > an.M(498.0f)) {
                    i3 = g09.E(498.0f, size, 2);
                    size = an.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i4 > an.M(528.0f)) {
                    i6 = g09.E(528.0f, i4, 2);
                    i4 = an.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams4.height = (i4 / 3) + (pwa.p == 0 ? an.M(40.0f) : 0);
            layoutParams4.width = size;
            layoutParams4.topMargin = i6;
            layoutParams4.leftMargin = i3;
            frameLayout2.setTag(Integer.valueOf(i6));
            frameLayout2.setLayoutParams(layoutParams4);
            int i7 = layoutParams4.topMargin + layoutParams4.height;
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams5.height = (M2 * 3) + an.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (an.S1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i8 = i4 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (an.S1()) {
                layoutParams6.topMargin = (i4 - i8) / 2;
            } else {
                layoutParams6.topMargin = i7;
            }
            layoutParams6.width = size;
            layoutParams6.height = -1;
            frameLayout.setLayoutParams(layoutParams6);
        }
        int M4 = an.M(z ? 52.0f : f);
        int i9 = 0;
        while (i9 < 12) {
            int i10 = 10;
            if (i9 != 0) {
                i10 = i9 == 10 ? 11 : i9 == 11 ? 9 : i9 - 1;
            }
            FrameLayout frameLayout3 = (FrameLayout) this.f.get(i9);
            FrameLayout.LayoutParams layoutParams7 = (FrameLayout.LayoutParams) frameLayout3.getLayoutParams();
            layoutParams7.topMargin = ((M3 + M2) * (i10 / 3)) + M4;
            layoutParams7.leftMargin = (M3 + M) * (i10 % 3);
            frameLayout3.setLayoutParams(layoutParams7);
            i9++;
        }
        super.onMeasure(i, i2);
    }

    public void setDelegate(te8 te8Var) {
        this.S = te8Var;
    }

    public void j() {
    }

    public void h(float f) {
    }
}
