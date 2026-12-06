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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class v58 extends FrameLayout implements ut7 {
    public static final int[] j0 = {R.id.passcode_btn_0, R.id.passcode_btn_1, R.id.passcode_btn_2, R.id.passcode_btn_3, R.id.passcode_btn_4, R.id.passcode_btn_5, R.id.passcode_btn_6, R.id.passcode_btn_7, R.id.passcode_btn_8, R.id.passcode_btn_9, R.id.passcode_btn_backspace, R.id.passcode_btn_fingerprint};
    public final ImageView E;
    public final ImageView F;
    public final View G;
    public int H;
    public final m35 I;
    public final nm0 J;
    public Bitmap K;
    public Canvas L;
    public int M;
    public final g99 N;
    public final Rect O;
    public t58 P;
    public boolean Q;
    public AnimatorSet R;
    public AnimatorSet S;
    public ValueAnimator T;
    public jxa U;
    public final LinkedList V;
    public final LinkedList W;
    public Drawable a;
    public final ArrayList a0;
    public final FrameLayout b;
    public float b0;
    public final TextView c;
    public int c0;
    public final FrameLayout d;
    public final q97 d0;
    public final b6 e;
    public int e0;
    public final ArrayList f;
    public c26 f0;
    public boolean g0;
    public final FrameLayout h;
    public ValueAnimator h0;
    public final int[] i0;
    public final s58 n;
    public final EditTextBoldCursor r;
    public final q58 s;
    public final ku w;
    public final TextView x;
    public final TextView y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public v58(Context context) {
        super(context);
        int i;
        String M0 = fg6.M0(2131743447, null);
        int i2 = 0;
        this.H = 0;
        m35 m35Var = new m35();
        this.I = m35Var;
        nm0 nm0Var = new nm0(m35Var, m35Var, m35Var);
        this.J = nm0Var;
        qf9 qf9Var = new qf9(0, false);
        this.O = new Rect();
        this.V = new LinkedList();
        this.W = new LinkedList();
        this.a0 = new ArrayList();
        this.c0 = -12;
        this.d0 = new q97(this, (byte) 7);
        final byte b = 1;
        this.g0 = true;
        this.i0 = new int[2];
        setWillNotDraw(false);
        setVisibility(8);
        ku kuVar = new ku(this, context);
        this.w = kuVar;
        kuVar.setWillNotDraw(false);
        addView(kuVar, n0f.c(-1.0f, -1));
        nm0Var.h = new wqc(kuVar);
        nm0Var.i = kuVar;
        nm0Var.g = qf9Var;
        g99 g99Var = new g99(context);
        this.N = g99Var;
        g99Var.f(R.raw.passcode_lock, 58, 58, null);
        g99Var.setAutoRepeat(false);
        addView(g99Var, n0f.e(58, 58, 51));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        kuVar.addView(frameLayout, n0f.c(-1.0f, -1));
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 18.33f);
        textView.setGravity(1);
        textView.setTypeface(ul.o());
        textView.setAlpha(0.0f);
        TextView l = er8.l(frameLayout, textView, n0f.d(-2, -2.0f, 81, 0.0f, 0.0f, 0.0f, 128.0f), context);
        this.y = l;
        l.setTextColor(-1);
        l.setTextSize(1, 15.0f);
        l.setGravity(1);
        l.setVisibility(4);
        kuVar.addView(l, n0f.e(-2, -2, 17));
        q58 q58Var = new q58(this, context);
        this.s = q58Var;
        frameLayout.addView(q58Var, n0f.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 46.0f));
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
        editTextBoldCursor.setCursorSize(ul.M(32.0f));
        frameLayout.addView(editTextBoldCursor, n0f.d(-1, -2.0f, 81, 70.0f, 0.0f, 70.0f, 0.0f));
        editTextBoldCursor.setOnEditorActionListener(new t6(this, (byte) 16));
        editTextBoldCursor.addTextChangedListener(new fm6(this, (byte) 5));
        editTextBoldCursor.setCustomSelectionActionModeCallback(new f58((byte) 1));
        ImageView imageView = new ImageView(context);
        this.E = imageView;
        imageView.setImageResource(R.drawable.passcode_check);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setBackgroundResource(R.drawable.bar_selector_lock);
        frameLayout.addView(imageView, n0f.d(60, 60.0f, 85, 0.0f, 0.0f, 10.0f, 4.0f));
        imageView.setContentDescription(fg6.M0(2131751312, null));
        final Object[] objArr = 0 == true ? 1 : 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: j58
            public final /* synthetic */ v58 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v34, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r2v42, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v10 */
            /* JADX WARN: Type inference failed for: r3v5, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v7 */
            /* JADX WARN: Type inference failed for: r3v8, types: [int] */
            /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List] */
            /* JADX WARN: Type inference failed for: r7v2 */
            /* JADX WARN: Type inference failed for: r7v3, types: [int] */
            /* JADX WARN: Type inference failed for: r7v4 */
            /* JADX WARN: Type inference failed for: r7v5, types: [int] */
            /* JADX WARN: Type inference failed for: r7v8 */
            /* JADX WARN: Type inference failed for: r7v9 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkedList linkedList;
                v58 v58Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b2 = objArr;
                v58 v58Var2 = this.b;
                switch (b2) {
                    case 0:
                        v58Var2.n(false);
                        break;
                    case 1:
                        v58Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = v58Var2.W;
                        LinkedList linkedList5 = v58Var2.V;
                        q58 q58Var2 = v58Var2.s;
                        if (v58Var2.g0 && !v58Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v58Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) q58Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) q58Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) q58Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            q58Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            if4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i4 = length;
                                        while (i4 < 4) {
                                            TextView textView2 = (TextView) arrayList2.get(i4);
                                            v58 v58Var3 = v58Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, q58Var2.c(i4)));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i4);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = q58Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            v58Var2 = v58Var3;
                                        }
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), (Property<TextView, Float>) property5, q58Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), (Property<TextView, Float>) property5, q58Var2.c(i5)));
                                        }
                                        jg0 jg0Var = (jg0) q58Var2.f;
                                        if (jg0Var != null) {
                                            ul.r(jg0Var);
                                            q58Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) q58Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        q58Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) q58Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) q58Var2.e).addListener(new p58(q58Var2, (byte) 1));
                                        ((AnimatorSet) q58Var2.e).start();
                                        ((v58) q58Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            v58 v58Var4 = v58Var;
                            if (intValue != 11) {
                                Drawable drawable = v58Var4.a;
                                if (drawable instanceof em7) {
                                    em7 em7Var = (em7) drawable;
                                    em7Var.A = null;
                                    em7Var.z();
                                    float f = em7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            em7Var.y();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        em7Var.x(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            v58Var4.a(em7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new jw6((Object) v58Var4, z3, (Object) em7Var, (byte) 7));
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
                                            Collections.sort(arrayList5, new ir7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) q58Var2.d).length() == 4) {
                                v58Var4.n(z);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        ImageView imageView2 = new ImageView(context);
        this.F = imageView2;
        imageView2.setImageResource(R.drawable.fingerprint);
        imageView2.setScaleType(scaleType);
        imageView2.setBackgroundResource(R.drawable.bar_selector_lock);
        frameLayout.addView(imageView2, n0f.d(60, 60.0f, 83, 10.0f, 0.0f, 0.0f, 4.0f));
        imageView2.setContentDescription(fg6.M0(2131754877, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: j58
            public final /* synthetic */ v58 b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v34, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r2v42, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v10 */
            /* JADX WARN: Type inference failed for: r3v5, types: [java.util.LinkedList] */
            /* JADX WARN: Type inference failed for: r3v7 */
            /* JADX WARN: Type inference failed for: r3v8, types: [int] */
            /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List] */
            /* JADX WARN: Type inference failed for: r7v2 */
            /* JADX WARN: Type inference failed for: r7v3, types: [int] */
            /* JADX WARN: Type inference failed for: r7v4 */
            /* JADX WARN: Type inference failed for: r7v5, types: [int] */
            /* JADX WARN: Type inference failed for: r7v8 */
            /* JADX WARN: Type inference failed for: r7v9 */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LinkedList linkedList;
                v58 v58Var;
                LinkedList linkedList2;
                boolean z;
                boolean z2;
                LinkedList linkedList3;
                int i3;
                boolean z3;
                boolean z4;
                byte b2 = b;
                v58 v58Var2 = this.b;
                switch (b2) {
                    case 0:
                        v58Var2.n(false);
                        break;
                    case 1:
                        v58Var2.b();
                        break;
                    default:
                        LinkedList linkedList4 = v58Var2.W;
                        LinkedList linkedList5 = v58Var2.V;
                        q58 q58Var2 = v58Var2.s;
                        if (v58Var2.g0 && !v58Var2.Q) {
                            int intValue = ((Integer) view.getTag()).intValue();
                            switch (intValue) {
                                case 0:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("0");
                                    z2 = z;
                                    break;
                                case 1:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("1");
                                    z2 = z;
                                    break;
                                case 2:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("2");
                                    z2 = z;
                                    break;
                                case 3:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("3");
                                    z2 = z;
                                    break;
                                case 4:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("4");
                                    z2 = z;
                                    break;
                                case 5:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("5");
                                    z2 = z;
                                    break;
                                case 6:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("6");
                                    z2 = z;
                                    break;
                                case 7:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("7");
                                    z2 = z;
                                    break;
                                case 8:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("8");
                                    z2 = z;
                                    break;
                                case 9:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    q58Var2.a("9");
                                    z2 = z;
                                    break;
                                case 10:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    v58Var.b();
                                    z2 = z;
                                    break;
                                case 11:
                                    ArrayList arrayList = (ArrayList) q58Var2.c;
                                    Property property = View.TRANSLATION_Y;
                                    Property property2 = View.ALPHA;
                                    Property property3 = View.SCALE_Y;
                                    Property property4 = View.SCALE_X;
                                    z = false;
                                    ArrayList arrayList2 = (ArrayList) q58Var2.b;
                                    Property property5 = View.TRANSLATION_X;
                                    StringBuilder sb = (StringBuilder) q58Var2.d;
                                    if (sb.length() == 0) {
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z2 = z;
                                        break;
                                    } else {
                                        try {
                                            q58Var2.performHapticFeedback(3);
                                        } catch (Exception e) {
                                            if4.g(e, true);
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        int length = sb.length() - 1;
                                        if (length != 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        linkedList = linkedList4;
                                        int i4 = length;
                                        while (i4 < 4) {
                                            TextView textView2 = (TextView) arrayList2.get(i4);
                                            v58 v58Var3 = v58Var2;
                                            if (textView2.getAlpha() != 0.0f) {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property4, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property3, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property, 0.0f));
                                                arrayList3.add(ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property5, q58Var2.c(i4)));
                                            } else {
                                                linkedList3 = linkedList5;
                                                i3 = 1;
                                            }
                                            TextView textView3 = (TextView) arrayList.get(i4);
                                            if (textView3.getAlpha() != 0.0f) {
                                                float[] fArr = new float[i3];
                                                fArr[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property4, fArr));
                                                float[] fArr2 = new float[i3];
                                                fArr2[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, fArr2));
                                                float[] fArr3 = new float[i3];
                                                fArr3[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property2, fArr3));
                                                float[] fArr4 = new float[i3];
                                                fArr4[0] = 0.0f;
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property, fArr4));
                                                float[] fArr5 = new float[i3];
                                                fArr5[0] = q58Var2.c(i4);
                                                arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr5));
                                            }
                                            i4++;
                                            linkedList5 = linkedList3;
                                            v58Var2 = v58Var3;
                                        }
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        if (length == 0) {
                                            sb.deleteCharAt(length);
                                        }
                                        for (int i5 = 0; i5 < length; i5++) {
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), (Property<TextView, Float>) property5, q58Var2.c(i5)));
                                            arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), (Property<TextView, Float>) property5, q58Var2.c(i5)));
                                        }
                                        jg0 jg0Var = (jg0) q58Var2.f;
                                        if (jg0Var != null) {
                                            ul.r(jg0Var);
                                            q58Var2.f = null;
                                        }
                                        AnimatorSet animatorSet = (AnimatorSet) q58Var2.e;
                                        if (animatorSet != null) {
                                            animatorSet.cancel();
                                        }
                                        AnimatorSet animatorSet2 = new AnimatorSet();
                                        q58Var2.e = animatorSet2;
                                        animatorSet2.setDuration(150L);
                                        ((AnimatorSet) q58Var2.e).playTogether(arrayList3);
                                        ((AnimatorSet) q58Var2.e).addListener(new p58(q58Var2, (byte) 1));
                                        ((AnimatorSet) q58Var2.e).start();
                                        ((v58) q58Var2.h).e();
                                        z2 = true;
                                        break;
                                    }
                                default:
                                    linkedList = linkedList4;
                                    v58Var = v58Var2;
                                    linkedList2 = linkedList5;
                                    z = false;
                                    z2 = z;
                                    break;
                            }
                            v58 v58Var4 = v58Var;
                            if (intValue != 11) {
                                Drawable drawable = v58Var4.a;
                                if (drawable instanceof em7) {
                                    em7 em7Var = (em7) drawable;
                                    em7Var.A = null;
                                    em7Var.z();
                                    float f = em7Var.f;
                                    if (intValue == 10) {
                                        if (z2) {
                                            em7Var.y();
                                            z4 = true;
                                        } else {
                                            z4 = z;
                                        }
                                        z3 = z;
                                    } else {
                                        z3 = true;
                                        em7Var.x(true);
                                        z4 = true;
                                    }
                                    if (z4) {
                                        if (f >= 1.0f) {
                                            v58Var4.a(em7Var);
                                        } else {
                                            ?? r3 = linkedList2;
                                            r3.offer(new jw6((Object) v58Var4, z3, (Object) em7Var, (byte) 7));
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
                                            Collections.sort(arrayList5, new ir7((byte) 3));
                                            int size2 = arrayList5.size();
                                            for (?? r32 = z; r32 < size2; r32++) {
                                                r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                            }
                                        }
                                    }
                                }
                            }
                            if (((StringBuilder) q58Var2.d).length() == 4) {
                                v58Var4.n(z);
                                break;
                            }
                        }
                        break;
                }
            }
        });
        View view = new View(context);
        this.G = view;
        view.setBackgroundColor(822083583);
        frameLayout.addView(view, n0f.a(-1.0f, 1.0f / ul.p, 87));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.d = frameLayout2;
        frameLayout2.setClipChildren(false);
        kuVar.addView(frameLayout2, n0f.e(-1, -1, 51));
        b6 b6Var = new b6(context, (byte) 22);
        this.e = b6Var;
        b6Var.setClipChildren(false);
        frameLayout2.addView(b6Var, n0f.e(-2, -2, 17));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.b = frameLayout3;
        b6Var.addView(frameLayout3, n0f.e(-2, -2, 49));
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(ul.o());
        textView2.setTextColor(-1);
        textView2.setText(M0);
        TextView l2 = er8.l(frameLayout3, textView2, n0f.d(-2, -2.0f, 49, 0.0f, 0.0f, 0.0f, 0.0f), context);
        this.c = l2;
        l2.setTextSize(1, 14.0f);
        l2.setTextColor(-1);
        l2.setText((CharSequence) null);
        frameLayout3.addView(l2, n0f.d(-2, -2.0f, 49, 0.0f, 23.0f, 0.0f, 0.0f));
        this.f = new ArrayList(10);
        while (true) {
            if (i2 >= 12) {
                break;
            }
            s58 s58Var = new s58(context);
            b7f.b(s58Var, 0.15f, 1.5f);
            s58Var.setTag(Integer.valueOf(i2));
            int[] iArr = j0;
            if (i2 == 11) {
                s58Var.setBackground(f(s58Var));
                int M = ul.M(30.0f);
                s58Var.setForeground(svb.i0(M, M, M, M, 0, 654311423, 654311423));
                s58Var.setImage(R.drawable.filled_clear);
                s58Var.setOnLongClickListener(new rt(this, (byte) 7));
                s58Var.setContentDescription(fg6.M0(2131754916, null));
                s58Var.setNextFocusForwardId(R.id.passcode_btn_0);
                s58Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
            } else if (i2 == 10) {
                this.n = s58Var;
                s58Var.setBackground(f(s58Var));
                int M2 = ul.M(30.0f);
                s58Var.setForeground(svb.i0(M2, M2, M2, M2, 0, 654311423, 654311423));
                s58Var.setContentDescription(fg6.M0(2131754877, null));
                s58Var.setImage(R.drawable.fingerprint);
                s58Var.setNextFocusForwardId(R.id.passcode_btn_1);
                s58Var.setAccessibilityTraversalBefore(R.id.passcode_btn_1);
            } else {
                s58Var.setBackground(f(s58Var));
                int M3 = ul.M(30.0f);
                s58Var.setForeground(svb.i0(M3, M3, M3, M3, 0, 654311423, 654311423));
                s58Var.setContentDescription(i2 + "");
                s58Var.setNum(i2);
                if (i2 == 0) {
                    s58Var.setNextFocusForwardId(R.id.passcode_btn_backspace);
                    s58Var.setAccessibilityTraversalBefore(R.id.passcode_btn_backspace);
                } else if (i2 != 9) {
                    int i3 = iArr[i2 + 1];
                    s58Var.setNextFocusForwardId(i3);
                    s58Var.setAccessibilityTraversalBefore(i3);
                } else if (g()) {
                    s58Var.setNextFocusForwardId(R.id.passcode_btn_fingerprint);
                    s58Var.setAccessibilityTraversalBefore(R.id.passcode_btn_fingerprint);
                } else {
                    s58Var.setNextFocusForwardId(R.id.passcode_btn_0);
                    s58Var.setAccessibilityTraversalBefore(R.id.passcode_btn_0);
                }
            }
            s58Var.setId(iArr[i2]);
            final byte b2 = 2;
            s58Var.setOnClickListener(new View.OnClickListener(this) { // from class: j58
                public final /* synthetic */ v58 b;

                {
                    this.b = this;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v34, types: [java.util.ArrayList] */
                /* JADX WARN: Type inference failed for: r2v42, types: [java.util.LinkedList] */
                /* JADX WARN: Type inference failed for: r3v10 */
                /* JADX WARN: Type inference failed for: r3v5, types: [java.util.LinkedList] */
                /* JADX WARN: Type inference failed for: r3v7 */
                /* JADX WARN: Type inference failed for: r3v8, types: [int] */
                /* JADX WARN: Type inference failed for: r6v1, types: [java.util.ArrayList, java.util.List] */
                /* JADX WARN: Type inference failed for: r7v2 */
                /* JADX WARN: Type inference failed for: r7v3, types: [int] */
                /* JADX WARN: Type inference failed for: r7v4 */
                /* JADX WARN: Type inference failed for: r7v5, types: [int] */
                /* JADX WARN: Type inference failed for: r7v8 */
                /* JADX WARN: Type inference failed for: r7v9 */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LinkedList linkedList;
                    v58 v58Var;
                    LinkedList linkedList2;
                    boolean z;
                    boolean z2;
                    LinkedList linkedList3;
                    int i32;
                    boolean z3;
                    boolean z4;
                    byte b22 = b2;
                    v58 v58Var2 = this.b;
                    switch (b22) {
                        case 0:
                            v58Var2.n(false);
                            break;
                        case 1:
                            v58Var2.b();
                            break;
                        default:
                            LinkedList linkedList4 = v58Var2.W;
                            LinkedList linkedList5 = v58Var2.V;
                            q58 q58Var2 = v58Var2.s;
                            if (v58Var2.g0 && !v58Var2.Q) {
                                int intValue = ((Integer) view2.getTag()).intValue();
                                switch (intValue) {
                                    case 0:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("0");
                                        z2 = z;
                                        break;
                                    case 1:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("1");
                                        z2 = z;
                                        break;
                                    case 2:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("2");
                                        z2 = z;
                                        break;
                                    case 3:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("3");
                                        z2 = z;
                                        break;
                                    case 4:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("4");
                                        z2 = z;
                                        break;
                                    case 5:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("5");
                                        z2 = z;
                                        break;
                                    case 6:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("6");
                                        z2 = z;
                                        break;
                                    case 7:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("7");
                                        z2 = z;
                                        break;
                                    case 8:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("8");
                                        z2 = z;
                                        break;
                                    case 9:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        q58Var2.a("9");
                                        z2 = z;
                                        break;
                                    case 10:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        v58Var.b();
                                        z2 = z;
                                        break;
                                    case 11:
                                        ArrayList arrayList = (ArrayList) q58Var2.c;
                                        Property property = View.TRANSLATION_Y;
                                        Property property2 = View.ALPHA;
                                        Property property3 = View.SCALE_Y;
                                        Property property4 = View.SCALE_X;
                                        z = false;
                                        ArrayList arrayList2 = (ArrayList) q58Var2.b;
                                        Property property5 = View.TRANSLATION_X;
                                        StringBuilder sb = (StringBuilder) q58Var2.d;
                                        if (sb.length() == 0) {
                                            linkedList = linkedList4;
                                            v58Var = v58Var2;
                                            linkedList2 = linkedList5;
                                            z2 = z;
                                            break;
                                        } else {
                                            try {
                                                q58Var2.performHapticFeedback(3);
                                            } catch (Exception e) {
                                                if4.g(e, true);
                                            }
                                            ArrayList arrayList3 = new ArrayList();
                                            int length = sb.length() - 1;
                                            if (length != 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            linkedList = linkedList4;
                                            int i4 = length;
                                            while (i4 < 4) {
                                                TextView textView22 = (TextView) arrayList2.get(i4);
                                                v58 v58Var3 = v58Var2;
                                                if (textView22.getAlpha() != 0.0f) {
                                                    linkedList3 = linkedList5;
                                                    i32 = 1;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property4, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property3, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property2, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property, 0.0f));
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView22, (Property<TextView, Float>) property5, q58Var2.c(i4)));
                                                } else {
                                                    linkedList3 = linkedList5;
                                                    i32 = 1;
                                                }
                                                TextView textView3 = (TextView) arrayList.get(i4);
                                                if (textView3.getAlpha() != 0.0f) {
                                                    float[] fArr = new float[i32];
                                                    fArr[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property4, fArr));
                                                    float[] fArr2 = new float[i32];
                                                    fArr2[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, fArr2));
                                                    float[] fArr3 = new float[i32];
                                                    fArr3[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property2, fArr3));
                                                    float[] fArr4 = new float[i32];
                                                    fArr4[0] = 0.0f;
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property, fArr4));
                                                    float[] fArr5 = new float[i32];
                                                    fArr5[0] = q58Var2.c(i4);
                                                    arrayList3.add(ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property5, fArr5));
                                                }
                                                i4++;
                                                linkedList5 = linkedList3;
                                                v58Var2 = v58Var3;
                                            }
                                            v58Var = v58Var2;
                                            linkedList2 = linkedList5;
                                            if (length == 0) {
                                                sb.deleteCharAt(length);
                                            }
                                            for (int i5 = 0; i5 < length; i5++) {
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList2.get(i5), (Property<TextView, Float>) property5, q58Var2.c(i5)));
                                                arrayList3.add(ObjectAnimator.ofFloat((TextView) arrayList.get(i5), (Property<TextView, Float>) property5, q58Var2.c(i5)));
                                            }
                                            jg0 jg0Var = (jg0) q58Var2.f;
                                            if (jg0Var != null) {
                                                ul.r(jg0Var);
                                                q58Var2.f = null;
                                            }
                                            AnimatorSet animatorSet = (AnimatorSet) q58Var2.e;
                                            if (animatorSet != null) {
                                                animatorSet.cancel();
                                            }
                                            AnimatorSet animatorSet2 = new AnimatorSet();
                                            q58Var2.e = animatorSet2;
                                            animatorSet2.setDuration(150L);
                                            ((AnimatorSet) q58Var2.e).playTogether(arrayList3);
                                            ((AnimatorSet) q58Var2.e).addListener(new p58(q58Var2, (byte) 1));
                                            ((AnimatorSet) q58Var2.e).start();
                                            ((v58) q58Var2.h).e();
                                            z2 = true;
                                            break;
                                        }
                                    default:
                                        linkedList = linkedList4;
                                        v58Var = v58Var2;
                                        linkedList2 = linkedList5;
                                        z = false;
                                        z2 = z;
                                        break;
                                }
                                v58 v58Var4 = v58Var;
                                if (intValue != 11) {
                                    Drawable drawable = v58Var4.a;
                                    if (drawable instanceof em7) {
                                        em7 em7Var = (em7) drawable;
                                        em7Var.A = null;
                                        em7Var.z();
                                        float f = em7Var.f;
                                        if (intValue == 10) {
                                            if (z2) {
                                                em7Var.y();
                                                z4 = true;
                                            } else {
                                                z4 = z;
                                            }
                                            z3 = z;
                                        } else {
                                            z3 = true;
                                            em7Var.x(true);
                                            z4 = true;
                                        }
                                        if (z4) {
                                            if (f >= 1.0f) {
                                                v58Var4.a(em7Var);
                                            } else {
                                                ?? r3 = linkedList2;
                                                r3.offer(new jw6((Object) v58Var4, z3, (Object) em7Var, (byte) 7));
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
                                                Collections.sort(arrayList5, new ir7((byte) 3));
                                                int size2 = arrayList5.size();
                                                for (?? r32 = z; r32 < size2; r32++) {
                                                    r2.remove(((Integer) arrayList5.get(r32)).intValue());
                                                }
                                            }
                                        }
                                    }
                                }
                                if (((StringBuilder) q58Var2.d).length() == 4) {
                                    v58Var4.n(z);
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
            this.f.add(s58Var);
            i2++;
        }
        for (i = 11; i >= 0; i--) {
            this.e.addView((FrameLayout) this.f.get(i), n0f.e(60, 60, 51));
        }
        c();
    }

    public final void a(em7 em7Var) {
        jxa jxaVar = this.U;
        if (jxaVar != null && jxaVar.f) {
            jxaVar.d();
        }
        ao4 ao4Var = new ao4(0.0f);
        em7Var.A = new sq6(ao4Var, (byte) 29);
        em7Var.z();
        jxa jxaVar2 = new jxa(ao4Var);
        jxaVar2.m = iq1.l(100.0f, 300.0f, 1.0f);
        this.U = jxaVar2;
        jxaVar2.a(new b31(this, em7Var, (byte) 4));
        this.U.b(new l20(em7Var, (byte) 9));
        this.U.h();
    }

    public final void b() {
        Activity X;
        x58 x58Var;
        if (this.Q || (X = ul.X(getContext())) == null || this.n.getVisibility() != 0 || a.x) {
            return;
        }
        byte b = 1;
        if (X instanceof LaunchActivity) {
            LaunchActivity launchActivity = (LaunchActivity) X;
            ArrayList arrayList = launchActivity.A0;
            if (!arrayList.isEmpty() || (x58Var = launchActivity.z0) == null) {
                if (f10.g(1, arrayList) != this) {
                    return;
                }
            } else if (this != x58Var.b) {
                return;
            }
        }
        try {
            if (new jk0(new ik0(getContext(), (byte) 0)).a(15) == 0 && yte.d() && !yte.a()) {
                mhd mhdVar = new mhd(LaunchActivity.H1, js.g(getContext()), new vp0(this, b));
                mk0 mk0Var = new mk0();
                mk0Var.a = fg6.M0(2131743447, null);
                mk0Var.c = fg6.M0(2131743389, null);
                mk0Var.d = (byte) 15;
                mhdVar.q(mk0Var.a(), null);
                o(false);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void c() {
        boolean g = g();
        int i = g ? 0 : 8;
        s58 s58Var = this.n;
        s58Var.setVisibility(i);
        if (fma.q == 1) {
            this.F.setVisibility(s58Var.getVisibility());
        }
        this.c.setText(fg6.M0(fma.q == 1 ? 2131751074 : g ? 2131751075 : 2131751076, null));
    }

    public final void d() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > fma.t) {
            long j = fma.s - (elapsedRealtime - fma.t);
            fma.s = j;
            if (j < 0) {
                fma.s = 0L;
            }
        }
        fma.t = elapsedRealtime;
        fma.x();
        long j2 = fma.s;
        EditTextBoldCursor editTextBoldCursor = this.r;
        FrameLayout frameLayout = this.h;
        q97 q97Var = this.d0;
        TextView textView = this.y;
        if (j2 <= 0) {
            ul.r(q97Var);
            if (textView.getVisibility() == 0) {
                textView.setVisibility(4);
                frameLayout.setVisibility(0);
                o(true);
                if (fma.q == 1) {
                    ul.G3(editTextBoldCursor);
                    return;
                }
                return;
            }
            return;
        }
        int max = Math.max(1, (int) Math.ceil(j2 / 1000.0d));
        if (max != this.e0) {
            textView.setText(fg6.a0(null, null, 2131743632, fg6.G(max, "Seconds", new Object[0])));
            this.e0 = max;
        }
        if (textView.getVisibility() != 0) {
            textView.setVisibility(0);
            frameLayout.setVisibility(4);
            o(false);
            ul.v1(editTextBoldCursor);
        }
        ul.r(q97Var);
        ul.f3(q97Var, 100L);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.S1) {
            c();
            if (((Boolean) objArr[0]).booleanValue() && fma.w) {
                b();
                return;
            }
            return;
        }
        if (i != yt7.q0 || objArr[0] == this) {
            return;
        }
        setVisibility(8);
        j();
    }

    public final void e() {
        q58 q58Var = this.s;
        boolean z = q58Var == null || ((StringBuilder) q58Var.d).length() > 0;
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            frameLayout.animate().cancel();
            er8.t(frameLayout.animate().alpha(z ? 0.0f : 1.0f).scaleX(z ? 0.8f : 1.0f).scaleY(z ? 0.8f : 1.0f), n63.h, 320L);
        }
    }

    public final u58 f(s58 s58Var) {
        rm0 rm0Var = new rm0(null);
        rm0Var.e = new ts7((byte) 24);
        if (Build.VERSION.SDK_INT < 29) {
            rm0Var.d(1308622847, 1308622847);
            rm0Var.c(452984831, 452984831);
            float O = ul.O(1.0f);
            float O2 = ul.O(0.6666667f);
            rm0Var.f = O;
            rm0Var.h = O2;
        }
        lm0 c = this.J.c(s58Var, rm0Var, true);
        c.s(ul.M(30.0f));
        return new u58(c);
    }

    public final boolean g() {
        if (ul.X(getContext()) != null && fma.C) {
            try {
                Context context = a.b;
                if (jl4.b(context) && jl4.a(context) && yte.d()) {
                    if (!yte.a()) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                if4.g(th, true);
            }
        }
        return false;
    }

    public final boolean i() {
        c26 c26Var = this.f0;
        if (c26Var == null || !c26Var.c()) {
            return true;
        }
        ul.v1(this.r);
        return false;
    }

    public final void k() {
        ul.r(this.d0);
    }

    public final void l() {
        if (this.Q) {
            return;
        }
        d();
        if (this.y.getVisibility() != 0) {
            if (fma.q == 1) {
                EditTextBoldCursor editTextBoldCursor = this.r;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    ul.G3(editTextBoldCursor);
                }
                ul.f3(new h58(this, (byte) 0), 200L);
            }
            b();
        }
    }

    public final void m(boolean z, int i, int i2, uh5 uh5Var) {
        View currentFocus;
        boolean z2;
        int i3;
        int i4;
        if (getVisibility() != 0) {
            this.Q = false;
        }
        c();
        d();
        Activity X = ul.X(getContext());
        int i5 = fma.q;
        TextView textView = this.y;
        EditTextBoldCursor editTextBoldCursor = this.r;
        if (i5 == 1) {
            if (!z && textView.getVisibility() != 0 && editTextBoldCursor != null) {
                editTextBoldCursor.requestFocus();
                ul.G3(editTextBoldCursor);
            }
        } else if (X != null && (currentFocus = X.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            ul.v1(X.getCurrentFocus());
        }
        if (getVisibility() == 0) {
            return;
        }
        setTranslationY(0.0f);
        this.a = null;
        boolean z3 = svb.r0() instanceof em7;
        ku kuVar = this.w;
        if (z3) {
            z2 = !svb.I.o();
            this.a = svb.r0();
            kuVar.setBackgroundColor(-1090519040);
        } else {
            if (!svb.V || "CJz3BZ6YGEYBAAAABboWp6SAv04".equals(svb.J0()) || "qeZWES8rGVIEAAAARfWlK1lnfiI".equals(svb.J0())) {
                if (!"d".equals(svb.J0())) {
                    String J0 = svb.J0();
                    if (!svb.i0 && !"CJz3BZ6YGEYBAAAABboWp6SAv04".equals(J0) && !"qeZWES8rGVIEAAAARfWlK1lnfiI".equals(J0)) {
                        Drawable r0 = svb.r0();
                        this.a = r0;
                        if (r0 instanceof bf0) {
                            kuVar.setBackgroundColor(570425344);
                        } else if (r0 != null) {
                            kuVar.setBackgroundColor(-1090519040);
                        } else {
                            kuVar.setBackgroundColor(-11436898);
                        }
                    }
                }
                kuVar.setBackgroundColor(-11436898);
            } else {
                mvb mvbVar = svb.I.j0;
                bf0 bf0Var = (mvbVar == null || (i3 = mvbVar.d) == 0 || (i4 = mvbVar.e) == 0) ? null : new bf0(bf0.c(mvbVar.h), new int[]{i3, i4});
                this.a = bf0Var;
                if (bf0Var == null) {
                    this.a = svb.r0();
                }
                if (this.a instanceof bf0) {
                    kuVar.setBackgroundColor(570425344);
                } else {
                    kuVar.setBackgroundColor(-1090519040);
                }
            }
            z2 = false;
        }
        Drawable drawable = this.a;
        if (drawable instanceof em7) {
            em7 em7Var = (em7) drawable;
            int[] iArr = em7Var.a;
            if (z2) {
                int[] iArr2 = new int[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    iArr2[i6] = svb.a(0.14f, 0.0f, iArr[i6]);
                }
                iArr = iArr2;
            }
            this.a = new em7(false, iArr[0], iArr[1], iArr[2], iArr[3]);
            if (em7Var.t == null || em7Var.s >= 0) {
                kuVar.setBackgroundColor(570425344);
            } else {
                kuVar.setBackgroundColor(2130706432);
            }
            ((em7) this.a).s(kuVar);
        }
        this.x.setText(fg6.M0(2131754217, null));
        int i7 = fma.q;
        ImageView imageView = this.F;
        ImageView imageView2 = this.E;
        b6 b6Var = this.e;
        q58 q58Var = this.s;
        if (i7 == 0) {
            if (textView.getVisibility() != 0) {
                b6Var.setVisibility(0);
            }
            editTextBoldCursor.setVisibility(8);
            q58Var.setVisibility(0);
            imageView2.setVisibility(8);
            imageView.setVisibility(8);
        } else if (i7 == 1) {
            editTextBoldCursor.setFilters(new InputFilter[0]);
            editTextBoldCursor.setInputType(yt7.M1);
            b6Var.setVisibility(8);
            editTextBoldCursor.setFocusable(true);
            editTextBoldCursor.setFocusableInTouchMode(true);
            editTextBoldCursor.setVisibility(0);
            q58Var.setVisibility(8);
            imageView2.setVisibility(0);
            imageView.setVisibility(this.n.getVisibility());
        }
        setVisibility(0);
        editTextBoldCursor.setTransformationMethod(PasswordTransformationMethod.getInstance());
        editTextBoldCursor.setText("");
        q58Var.b(false);
        if (z) {
            setAlpha(0.0f);
            getViewTreeObserver().addOnGlobalLayoutListener(new o58(this, i, i2, uh5Var));
            requestLayout();
        } else {
            setAlpha(1.0f);
            this.b0 = 1.0f;
            h(1.0f);
            g99 g99Var = this.N;
            g99Var.setScaleX(1.0f);
            g99Var.setScaleY(1.0f);
            g99Var.i();
            g99Var.getAnimatedDrawable().J(38, false, false);
            if (uh5Var != null) {
                uh5Var.run();
            }
        }
        setOnTouchListener(new i12((byte) 15));
    }

    public final void n(boolean z) {
        if (this.Q || getVisibility() != 0) {
            return;
        }
        EditTextBoldCursor editTextBoldCursor = this.r;
        byte b = 1;
        if (!z) {
            if (fma.s > 0) {
                return;
            }
            int i = fma.q;
            q58 q58Var = this.s;
            String sb = i == 0 ? ((StringBuilder) q58Var.d).toString() : i == 1 ? editTextBoldCursor.getText().toString() : "";
            int length = sb.length();
            FrameLayout frameLayout = this.b;
            by0 by0Var = by0.s;
            if (length == 0) {
                by0Var.a();
                int i2 = -this.c0;
                this.c0 = i2;
                ul.C3(i2, frameLayout, null);
                return;
            }
            if (!fma.g(sb)) {
                fma.r();
                if (fma.s > 0) {
                    d();
                }
                editTextBoldCursor.setText("");
                q58Var.b(true);
                by0Var.a();
                int i3 = -this.c0;
                this.c0 = i3;
                ul.C3(i3, frameLayout, null);
                Drawable drawable = this.a;
                if (drawable instanceof em7) {
                    em7 em7Var = (em7) drawable;
                    LinkedList linkedList = this.V;
                    linkedList.clear();
                    LinkedList linkedList2 = this.W;
                    linkedList2.clear();
                    jxa jxaVar = this.U;
                    if (jxaVar == null || !jxaVar.f) {
                        em7Var.o(true);
                        return;
                    } else {
                        linkedList.offer(new cm7(em7Var, (byte) 2));
                        linkedList2.offer(Boolean.FALSE);
                        return;
                    }
                }
                return;
            }
        }
        this.Q = true;
        k();
        fma.u = 0;
        editTextBoldCursor.clearFocus();
        ul.v1(editTextBoldCursor);
        if (yte.d() && yte.a()) {
            try {
                yte.c().deleteEntry("tmessages_passcode");
            } catch (KeyStoreException e) {
                if4.g(e, true);
            }
            yte.c = null;
            yte.b(false);
        }
        fma.w = false;
        fma.x();
        yt7.e().k(yt7.p0, new Object[0]);
        setOnTouchListener(null);
        t58 t58Var = this.P;
        if (t58Var != null) {
            t58Var.h(this);
        }
        AnimatorSet animatorSet = this.R;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.R = null;
        }
        AnimatorSet animatorSet2 = this.S;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
            this.S = null;
        }
        g99 g99Var = this.N;
        g99Var.getAnimatedDrawable().L(71);
        g99Var.getAnimatedDrawable().J(37, false, false);
        g99Var.d();
        ul.e3(new h58(this, b));
    }

    public final void o(boolean z) {
        ValueAnimator valueAnimator = this.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.g0 = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e.getAlpha(), z ? 1.0f : 0.0f);
        this.h0 = ofFloat;
        ofFloat.addUpdateListener(new i58(this, (byte) 1));
        this.h0.addListener(new oi4((byte) 19, this, z));
        this.h0.setInterpolator(n63.h);
        this.h0.setDuration(320L);
        this.h0.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.e().b(this, yt7.S1);
        yt7.e().b(this, yt7.q0);
        if (this.f0 == null && (getParent() instanceof View)) {
            this.f0 = new c26((View) getParent(), false, new cn7(this, (byte) 8));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
        this.Q = true;
        AnimatorSet animatorSet = this.R;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.S;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        ValueAnimator valueAnimator = this.T;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.T.cancel();
            this.T = null;
        }
        yt7.e().n(this, yt7.S1);
        yt7.e().n(this, yt7.q0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View rootView = getRootView();
        int height = (rootView.getHeight() - ul.m) - ul.q1(rootView);
        Rect rect = this.O;
        getWindowVisibleDisplayFrame(rect);
        this.H = height - (rect.bottom - rect.top);
        if (fma.q == 1 && (ul.Q1() || getContext().getResources().getConfiguration().orientation != 2)) {
            FrameLayout frameLayout = this.h;
            int intValue = frameLayout.getTag() != null ? ((Integer) frameLayout.getTag()).intValue() : 0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams.topMargin = ((intValue + layoutParams.height) - (this.H / 2)) - ul.m;
            frameLayout.setLayoutParams(layoutParams);
        }
        super.onLayout(z, i, i2, i3, i4);
        TextView textView = this.x;
        int[] iArr = this.i0;
        textView.getLocationInWindow(iArr);
        boolean Q1 = ul.Q1();
        g99 g99Var = this.N;
        if (Q1 || getContext().getResources().getConfiguration().orientation != 2) {
            int M = iArr[1] - ul.M(100.0f);
            this.M = M;
            g99Var.setTranslationY(M);
        } else {
            int M2 = iArr[1] - ul.M(100.0f);
            this.M = M2;
            g99Var.setTranslationY(M2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        float f2;
        float f3;
        int size = View.MeasureSpec.getSize(i);
        int i4 = ul.q.y;
        int M = ul.M(28.0f);
        int M2 = ul.M(16.0f);
        int M3 = ul.M(60.0f);
        boolean z = !ul.Q1() && getContext().getResources().getConfiguration().orientation == 2;
        View view = this.G;
        if (view != null) {
            view.setVisibility(fma.q == 1 ? 0 : 8);
        }
        b6 b6Var = this.e;
        FrameLayout frameLayout = this.d;
        FrameLayout frameLayout2 = this.h;
        g99 g99Var = this.N;
        if (z) {
            if (fma.q == 0) {
                f2 = 29.0f;
                f3 = size / 2.0f;
            } else {
                f2 = 29.0f;
                f3 = size;
            }
            g99Var.setTranslationX((f3 / 2.0f) - ul.M(f2));
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams.width = fma.q == 0 ? size / 2 : size;
            layoutParams.height = ul.M(180.0f);
            layoutParams.topMargin = er8.E(140.0f, i4, 2) + (fma.q == 0 ? ul.M(40.0f) : 0);
            frameLayout2.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams2.height = i4;
            int i5 = size / 2;
            layoutParams2.leftMargin = i5;
            layoutParams2.topMargin = ul.m;
            layoutParams2.width = i5;
            frameLayout.setLayoutParams(layoutParams2);
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams3.height = (M2 * 3) + ul.M(82.0f) + (M3 << 2);
            layoutParams3.width = (M3 * 3) + (M << 1);
            layoutParams3.gravity = 17;
            b6Var.setLayoutParams(layoutParams3);
            f = 82.0f;
        } else {
            g99Var.setTranslationX((size / 2.0f) - ul.M(29.0f));
            int i6 = ul.m;
            if (ul.Q1()) {
                if (size > ul.M(498.0f)) {
                    i3 = er8.E(498.0f, size, 2);
                    size = ul.M(498.0f);
                } else {
                    i3 = 0;
                }
                f = 82.0f;
                if (i4 > ul.M(528.0f)) {
                    i6 = er8.E(528.0f, i4, 2);
                    i4 = ul.M(528.0f);
                }
            } else {
                f = 82.0f;
                i3 = 0;
            }
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams4.height = (i4 / 3) + (fma.q == 0 ? ul.M(40.0f) : 0);
            layoutParams4.width = size;
            layoutParams4.topMargin = i6;
            layoutParams4.leftMargin = i3;
            frameLayout2.setTag(Integer.valueOf(i6));
            frameLayout2.setLayoutParams(layoutParams4);
            int i7 = layoutParams4.topMargin + layoutParams4.height;
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) b6Var.getLayoutParams();
            layoutParams5.height = (M2 * 3) + ul.M(f) + (M3 << 2);
            layoutParams5.width = (M3 * 3) + (M << 1);
            if (ul.Q1()) {
                layoutParams5.gravity = 17;
            } else {
                layoutParams5.gravity = 49;
            }
            b6Var.setLayoutParams(layoutParams5);
            int i8 = i4 - layoutParams5.height;
            FrameLayout.LayoutParams layoutParams6 = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            layoutParams6.leftMargin = i3;
            if (ul.Q1()) {
                layoutParams6.topMargin = (i4 - i8) / 2;
            } else {
                layoutParams6.topMargin = i7;
            }
            layoutParams6.width = size;
            layoutParams6.height = -1;
            frameLayout.setLayoutParams(layoutParams6);
        }
        int M4 = ul.M(z ? 52.0f : f);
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

    public void setDelegate(t58 t58Var) {
        this.P = t58Var;
    }

    public void h(float f) {
    }

    public void j() {
    }
}
