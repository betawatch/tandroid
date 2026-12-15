// default package

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w69 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public ioa K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public u69 b;
    public jc6 c;
    public LinearLayout d;
    public cma[] e;
    public qvb[] f;
    public ywb h;
    public ywb n;
    public hva r;
    public nb9[] s;
    public int w;
    public r69 x;
    public String y;

    public w69() {
        super(null);
        this.e = new cma[3];
        this.f = new qvb[2];
        this.s = new nb9[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new s69(this, (byte) 0);
        this.K = new ioa(r69.i);
        this.J = true;
    }

    public final void a0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(w9d.l(editTextBoldCursor.getText().toString())) || w9d.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new h29(this, (byte) 3));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                izb.X(this.h.getTextView(), z2 ? gyb.k6 : gyb.t6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.D6));
        hashSet.add(Integer.valueOf(gyb.v6));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.b7));
        hashSet.add(Integer.valueOf(gyb.a7));
        hashSet.add(Integer.valueOf(gyb.X6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.m8));
    }

    public final void b0(int i, boolean z, mi7 mi7Var) {
        nb9[] nb9VarArr = this.s;
        qvb[] qvbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) f73.f).setDuration(250L);
                if (mi7Var != null) {
                    duration.addListener((Transition.TransitionListener) new k7(mi7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                qvbVarArr[0].setVisibility(0);
                qvbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                qvbVarArr[0].setVisibility(8);
                qvbVarArr[1].setVisibility(0);
                qvbVarArr[1].setText(ki6.M0(2131743335, null) + "\n\n" + ki6.M0(2131743334, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                qvbVarArr[0].setVisibility(8);
                qvbVarArr[1].setVisibility(0);
                qvbVarArr[1].setText(ki6.M0(2131743330, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            nb9VarArr[0].a(this.w == 1, z);
            nb9VarArr[1].a(this.w == 2, z);
            nb9VarArr[2].a(this.w == 3, z);
            a0(z);
        }
    }

    public final void c0(Context context, String str) {
        r79 r79Var = new r79(context, ki6.M0(2131745082, null), str, ki6.M0(2131746146, null), true);
        r79Var.m1.setImageBitmap(oqb.e(bm.M(60.0f), bm.M(60.0f), bm.y2(null, R.raw.qr_dog)));
        showDialog(r79Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        qvb[] qvbVarArr = this.f;
        ioa ioaVar = this.K;
        cma[] cmaVarArr = this.e;
        nb9[] nb9VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(ki6.M0(2131746246, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        ir5 ir5Var = this.parentLayout;
        final byte b2 = 0;
        if (ir5Var != null && ((ActionBarLayout) ir5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 5));
        this.r = this.simpleActionBar.C(1, ki6.M0(2131745586, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new jc6(context);
        u69 u69Var = new u69(context, this.c, this.resourceProvider, true);
        this.b = u69Var;
        u69Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        bm.x3(this.b, gyb.v0(null, gyb.m8, false));
        int i = -1;
        frameLayout.addView(this.b, l3f.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: t69
            public final /* synthetic */ w69 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                w69 w69Var = this.b;
                switch (b3) {
                    case 0:
                        w69Var.b0(r69.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        r69 r69Var = w69Var.x;
                        if (r69Var != null) {
                            int i2 = r69Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = w69Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    w69Var.b0(i2, true, new mi7(w69Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = w69Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = w69Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = w69Var.x.d;
                                        } else if (i3 == 3) {
                                            str = w69Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = w69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            w69Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                w69Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                w69Var.a[i3].setText(str);
                                            }
                                        }
                                    }
                                    i3++;
                                }
                            }
                        }
                        break;
                }
            }
        };
        int i2 = 0;
        while (i2 < 3) {
            int f = r69.f(i2);
            nb9 nb9Var = new nb9(context, null);
            nb9VarArr[i2] = nb9Var;
            izb.R(nb9Var, gyb.K0(true), izb.M(gyb.X5), izb.M(gyb.c6), null);
            nb9VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                nb9VarArr[i2].c(ki6.M0(2131743340, null), f == this.w, true);
            } else if (i2 == 1) {
                nb9VarArr[i2].c(ki6.M0(2131743337, null), f == this.w, true);
            } else {
                nb9VarArr[i2].c(ki6.M0(2131743331, null), f == this.w, false);
            }
            this.c.addView(nb9VarArr[i2], l3f.o(-1, 50));
            nb9VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        cma cmaVar = new cma(context, (ss9) null);
        cmaVarArr[0] = cmaVar;
        this.c.addView(cmaVar, l3f.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(bm.M(1.0f));
        this.d.setOutlineProvider(null);
        int i3 = -1;
        this.c.addView(this.d, l3f.o(-1, -2));
        int i4 = 5;
        this.a = new EditTextBoldCursor[5];
        int i5 = 0;
        while (i5 < i4) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, l3f.o(i3, 64));
            this.a[i5] = new EditTextBoldCursor(context);
            this.a[i5].setTag(Integer.valueOf(i5));
            this.a[i5].setTextSize(1, 16.0f);
            izb.A(this.a[i5], gyb.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i5];
            int i6 = gyb.A6;
            izb.X(editTextBoldCursor, i6, null);
            this.a[i5].setBackground(null);
            izb.v(this.a[i5], i6, null);
            this.a[i5].setCursorSize(bm.M(20.0f));
            this.a[i5].setCursorWidth(1.5f);
            this.a[i5].setSingleLine(true);
            this.a[i5].setGravity((ki6.a0 ? 5 : 3) | 16);
            izb.z(this.a[i5], gyb.F6, null);
            this.a[i5].setTransformHintToHeader(true);
            izb.F(this.a[i5], gyb.e6, gyb.f6, gyb.j7, null);
            if (i5 == 0) {
                this.a[i5].setInputType(524305);
                this.a[i5].addTextChangedListener(new v69(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i5 == 1) {
                    editTextBoldCursorArr[i5].setInputType(2);
                    this.a[i5].addTextChangedListener(new v69(this, (byte) 1));
                } else if (i5 == 3) {
                    editTextBoldCursorArr[i5].setInputType(uv7.M1);
                    this.a[i5].setTypeface(Typeface.DEFAULT);
                    this.a[i5].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i5].setInputType(524289);
                }
            }
            if (i5 == 4) {
                this.a[i5].addTextChangedListener(new v69(this, (byte) 2));
            }
            this.a[i5].setImeOptions(268435461);
            if (i5 == 0) {
                this.a[i5].setHintText(ki6.M0(2131743349, null));
                this.a[i5].setText(ioaVar.a.b);
            } else if (i5 == 1) {
                this.a[i5].setHintText(ki6.M0(2131743344, null));
                this.a[i5].setText(Integer.toString(ioaVar.a.c));
            } else if (i5 == 2) {
                this.a[i5].setHintText(ki6.M0(2131743332, null));
                this.a[i5].setText(ioaVar.a.d);
            } else if (i5 == 3) {
                this.a[i5].setHintText(ki6.M0(2131743345, null));
                this.a[i5].setText(ioaVar.a.e);
            } else if (i5 == 4) {
                this.a[i5].setHintText(ki6.M0(2131743342, null));
                this.a[i5].setText(ioaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i5];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i5].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i5], l3f.d(-1, -1.0f, 51, 17.0f, i5 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i5].setOnEditorActionListener(new t6(this, (byte) 20));
            i5++;
            i4 = 5;
            i3 = -1;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            qvb qvbVar = new qvb(context);
            qvbVarArr[i7] = qvbVar;
            if (i7 == 0) {
                qvbVar.setText(ki6.M0(2131743346, null));
            } else {
                qvbVar.setText(ki6.M0(2131743335, null) + "\n\n" + ki6.M0(2131743334, null));
                qvbVarArr[i7].setVisibility(8);
            }
            this.c.addView(qvbVarArr[i7], l3f.o(-1, -2));
        }
        ywb ywbVar = new ywb(this.fragmentView.getContext());
        this.n = ywbVar;
        zv9 K0 = gyb.K0(true);
        int i8 = gyb.X5;
        ezb M = izb.M(i8);
        int i9 = gyb.c6;
        ezb M2 = izb.M(i9);
        ywbVar.setBackground(K0);
        izb.j(ywbVar, K0, M, M2, null);
        this.n.b(ki6.M0(2131747076, null), false);
        TextView textView = this.n.getTextView();
        int i10 = gyb.k6;
        izb.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: t69
            public final /* synthetic */ w69 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                w69 w69Var = this.b;
                switch (b3) {
                    case 0:
                        w69Var.b0(r69.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        r69 r69Var = w69Var.x;
                        if (r69Var != null) {
                            int i22 = r69Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = w69Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    w69Var.b0(i22, true, new mi7(w69Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = w69Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = w69Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = w69Var.x.d;
                                        } else if (i32 == 3) {
                                            str = w69Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = w69Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            w69Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                w69Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                w69Var.a[i32].setText(str);
                                            }
                                        }
                                    }
                                    i32++;
                                }
                            }
                        }
                        break;
                }
            }
        });
        this.c.addView(this.n, 0, l3f.o(-1, -2));
        this.n.setVisibility(8);
        cma cmaVar2 = new cma(this.fragmentView.getContext(), (ss9) null);
        cmaVarArr[2] = cmaVar2;
        this.c.addView(cmaVar2, 1, l3f.o(-1, -2));
        cmaVarArr[2].setVisibility(8);
        ywb ywbVar2 = new ywb(context);
        this.h = ywbVar2;
        zv9 K02 = gyb.K0(true);
        ezb M3 = izb.M(i8);
        ezb M4 = izb.M(i9);
        ywbVar2.setBackground(K02);
        izb.j(ywbVar2, K02, M3, M4, null);
        this.h.b(ki6.M0(2131745093, null), false);
        izb.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, l3f.o(-1, -2));
        this.h.setOnClickListener(new ny8(this, context, (byte) 3));
        cma cmaVar3 = new cma(context, (ss9) null);
        cmaVarArr[1] = cmaVar3;
        this.c.addView(cmaVar3, l3f.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        a0(false);
        this.w = 0;
        b0(ioaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        d0();
        return this.fragmentView;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0() {
        String str;
        cma[] cmaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        r69 r69Var = null;
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            try {
                str = primaryClip.getItemAt(0).coerceToText(this.fragmentView.getContext()).toString();
            } catch (Exception unused) {
            }
            if (TextUtils.equals(str, this.y)) {
                this.x = null;
                this.y = str;
                if (str != null) {
                    try {
                        r69Var = r69.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (r69Var != null && r69Var.g()) {
                        this.x = r69Var;
                    }
                }
                r69 r69Var2 = this.x;
                ywb ywbVar = this.n;
                if (r69Var2 != null) {
                    if (ywbVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        cmaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (ywbVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    cmaVarArr[2].setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        str = null;
        if (TextUtils.equals(str, this.y)) {
        }
    }

    public final void e0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = gyb.v0(null, gyb.m8, false)) != this.N) {
                this.N = v0;
                bm.x3(this.b, v0);
            }
            if (this.a == null) {
                return;
            }
            gyb.t0(gyb.B6);
            gyb.t0(gyb.A6);
            gyb.t0(gyb.F6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    izb.l(editTextBoldCursor, 34, gyb.B6, null);
                    izb.v(this.a[i], gyb.A6, null);
                    izb.z(this.a[i], gyb.F6, null);
                }
                i++;
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final m7a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kzb(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.m8));
        arrayList.add(new kzb(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new kzb(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.B6));
                arrayList.add(new kzb(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.F6));
                i2++;
            }
        } else {
            arrayList.add(new kzb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.A6));
            arrayList.add(new kzb((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.B6));
        }
        arrayList.add(new kzb((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.X5));
        int i3 = 0;
        while (true) {
            cma[] cmaVarArr = this.e;
            if (i3 >= cmaVarArr.length) {
                break;
            }
            cma cmaVar = cmaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.I.removePrimaryClipChangedListener(this.M);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bm.Y2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        d0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                izb.X(this.h.getTextView(), this.G ? gyb.k6 : gyb.t6, null);
            }
            e0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            bm.H3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
