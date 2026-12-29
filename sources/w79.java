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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class w79 extends e {
    public float H;
    public float[] I;
    public boolean J;
    public ValueAnimator K;
    public ClipboardManager L;
    public final boolean M;
    public zoa N;
    public boolean O;
    public ClipboardManager.OnPrimaryClipChangedListener P;
    public int Q;
    public EditTextBoldCursor[] a;
    public u79 b;
    public qc6 c;
    public LinearLayout d;
    public tma[] e;
    public fje[] f;
    public nke h;
    public nke n;
    public jva r;
    public pc9[] s;
    public int w;
    public r79 x;
    public String y;

    public w79() {
        super(null);
        this.e = new tma[3];
        this.f = new fje[2];
        this.s = new pc9[3];
        this.H = 1.0f;
        this.I = new float[2];
        this.J = true;
        this.P = new s79(this, (byte) 0);
        this.N = new zoa(r79.i);
        this.M = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.b7));
        hashSet.add(Integer.valueOf(yle.a7));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        fje[] fjeVarArr = this.f;
        zoa zoaVar = this.N;
        tma[] tmaVarArr = this.e;
        pc9[] pc9VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(fj6.M0(2131746135, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        lr5 lr5Var = this.parentLayout;
        final byte b2 = 0;
        if (lr5Var != null && ((ActionBarLayout) lr5Var).W0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 8));
        this.r = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new qc6(context);
        u79 u79Var = new u79(context, this.c, this.resourceProvider, true);
        this.b = u79Var;
        u79Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        nm.z3(this.b, yle.v0(null, yle.m8, false));
        int i = -1;
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: t79
            public final /* synthetic */ w79 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                w79 w79Var = this.b;
                switch (b3) {
                    case 0:
                        w79Var.i0(r79.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        r79 r79Var = w79Var.x;
                        if (r79Var != null) {
                            int i2 = r79Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = w79Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    w79Var.i0(i2, true, new yl7(w79Var, i2, (byte) 14));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = w79Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = w79Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = w79Var.x.d;
                                        } else if (i3 == 3) {
                                            str = w79Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = w79Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            w79Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                w79Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                w79Var.a[i3].setText(str);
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
            int f = r79.f(i2);
            pc9 pc9Var = new pc9(context, null);
            pc9VarArr[i2] = pc9Var;
            ane.R(pc9Var, yle.L0(true), ane.M(yle.X5), ane.M(yle.c6), null);
            pc9VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                pc9VarArr[i2].c(fj6.M0(2131743197, null), f == this.w, true);
            } else if (i2 == 1) {
                pc9VarArr[i2].c(fj6.M0(2131743194, null), f == this.w, true);
            } else {
                pc9VarArr[i2].c(fj6.M0(2131743188, null), f == this.w, false);
            }
            this.c.addView(pc9VarArr[i2], euh.o(-1, 50));
            pc9VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        tma tmaVar = new tma(context, (y69) null);
        tmaVarArr[0] = tmaVar;
        this.c.addView(tmaVar, euh.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(nm.M(1.0f));
        this.d.setOutlineProvider(null);
        this.c.addView(this.d, euh.o(-1, -2));
        this.a = new EditTextBoldCursor[5];
        int i3 = 0;
        for (int i4 = 5; i3 < i4; i4 = 5) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, euh.o(-1, 64));
            this.a[i3] = new EditTextBoldCursor(context);
            this.a[i3].setTag(Integer.valueOf(i3));
            this.a[i3].setTextSize(1, 16.0f);
            ane.A(this.a[i3], yle.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i3];
            int i5 = yle.A6;
            ane.X(editTextBoldCursor, i5, null);
            this.a[i3].setBackground(null);
            ane.v(this.a[i3], i5, null);
            this.a[i3].setCursorSize(nm.M(20.0f));
            this.a[i3].setCursorWidth(1.5f);
            this.a[i3].setSingleLine(true);
            this.a[i3].setGravity((fj6.a0 ? 5 : 3) | 16);
            ane.z(this.a[i3], yle.F6, null);
            this.a[i3].setTransformHintToHeader(true);
            ane.F(this.a[i3], yle.e6, yle.f6, yle.j7, null);
            if (i3 == 0) {
                this.a[i3].setInputType(524305);
                this.a[i3].addTextChangedListener(new v79(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i3 == 1) {
                    editTextBoldCursorArr[i3].setInputType(2);
                    this.a[i3].addTextChangedListener(new v79(this, (byte) 1));
                } else if (i3 == 3) {
                    editTextBoldCursorArr[i3].setInputType(ex7.M1);
                    this.a[i3].setTypeface(Typeface.DEFAULT);
                    this.a[i3].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i3].setInputType(524289);
                }
            }
            if (i3 == 4) {
                this.a[i3].addTextChangedListener(new v79(this, (byte) 2));
            }
            this.a[i3].setImeOptions(268435461);
            if (i3 == 0) {
                this.a[i3].setHintText(fj6.M0(2131743206, null));
                this.a[i3].setText(zoaVar.a.b);
            } else if (i3 == 1) {
                this.a[i3].setHintText(fj6.M0(2131743201, null));
                this.a[i3].setText(Integer.toString(zoaVar.a.c));
            } else if (i3 == 2) {
                this.a[i3].setHintText(fj6.M0(2131743189, null));
                this.a[i3].setText(zoaVar.a.d);
            } else if (i3 == 3) {
                this.a[i3].setHintText(fj6.M0(2131743202, null));
                this.a[i3].setText(zoaVar.a.e);
            } else if (i3 == 4) {
                this.a[i3].setHintText(fj6.M0(2131743199, null));
                this.a[i3].setText(zoaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i3];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i3].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i3], euh.d(-1, -1.0f, 51, 17.0f, i3 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i3].setOnEditorActionListener(new s6(this, (byte) 21));
            i3++;
        }
        for (int i6 = 0; i6 < 2; i6++) {
            fje fjeVar = new fje(context);
            fjeVarArr[i6] = fjeVar;
            if (i6 == 0) {
                fjeVar.setText(fj6.M0(2131743203, null));
            } else {
                fjeVar.setText(fj6.M0(2131743192, null) + "\n\n" + fj6.M0(2131743191, null));
                fjeVarArr[i6].setVisibility(8);
            }
            this.c.addView(fjeVarArr[i6], euh.o(-1, -2));
        }
        nke nkeVar = new nke(this.fragmentView.getContext());
        this.n = nkeVar;
        qw9 L0 = yle.L0(true);
        int i7 = yle.X5;
        wme M = ane.M(i7);
        int i8 = yle.c6;
        wme M2 = ane.M(i8);
        nkeVar.setBackground(L0);
        ane.j(nkeVar, L0, M, M2, null);
        this.n.b(fj6.M0(2131746966, null), false);
        TextView textView = this.n.getTextView();
        int i9 = yle.k6;
        ane.X(textView, i9, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: t79
            public final /* synthetic */ w79 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                w79 w79Var = this.b;
                switch (b3) {
                    case 0:
                        w79Var.i0(r79.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        r79 r79Var = w79Var.x;
                        if (r79Var != null) {
                            int i22 = r79Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = w79Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    w79Var.i0(i22, true, new yl7(w79Var, i22, (byte) 14));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = w79Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = w79Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = w79Var.x.d;
                                        } else if (i32 == 3) {
                                            str = w79Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = w79Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            w79Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                w79Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                w79Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, euh.o(-1, -2));
        this.n.setVisibility(8);
        tma tmaVar2 = new tma(this.fragmentView.getContext(), (y69) null);
        tmaVarArr[2] = tmaVar2;
        this.c.addView(tmaVar2, 1, euh.o(-1, -2));
        tmaVarArr[2].setVisibility(8);
        nke nkeVar2 = new nke(context);
        this.h = nkeVar2;
        qw9 L02 = yle.L0(true);
        wme M3 = ane.M(i7);
        wme M4 = ane.M(i8);
        nkeVar2.setBackground(L02);
        ane.j(nkeVar2, L02, M3, M4, null);
        this.h.b(fj6.M0(2131744982, null), false);
        ane.X(this.h.getTextView(), i9, null);
        this.c.addView(this.h, euh.o(-1, -2));
        this.h.setOnClickListener(new rz8(this, context, (byte) 3));
        tma tmaVar3 = new tma(context, (y69) null);
        tmaVarArr[1] = tmaVar3;
        this.c.addView(tmaVar3, euh.o(-1, -2));
        this.L = (ClipboardManager) context.getSystemService("clipboard");
        this.J = true;
        this.H = 1.0f;
        h0(false);
        this.w = 0;
        i0(zoaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        k0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final m8a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.m8));
        arrayList.add(new cne(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new cne(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.B6));
                arrayList.add(new cne(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.F6));
                i2++;
            }
        } else {
            arrayList.add(new cne((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A6));
            arrayList.add(new cne((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.B6));
        }
        arrayList.add(new cne((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        int i3 = 0;
        while (true) {
            tma[] tmaVarArr = this.e;
            if (i3 >= tmaVarArr.length) {
                break;
            }
            tma tmaVar = tmaVarArr[i3];
            i3++;
        }
        for (int i4 = 0; i4 < this.f.length; i4++) {
        }
        return arrayList;
    }

    public final void h0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.A(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(d0g.l(editTextBoldCursor.getText().toString())) || d0g.f(this.a[4].getText().toString()) == null);
        if (this.J != z2) {
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.K = ofFloat;
                ofFloat.setDuration(200L);
                this.K.addUpdateListener(new h09(this, (byte) 6));
            }
            if (z) {
                float[] fArr = this.I;
                fArr[0] = this.H;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.K.start();
            } else {
                this.H = z2 ? 1.0f : 0.0f;
                ane.X(this.h.getTextView(), z2 ? yle.k6 : yle.t6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.J = z2;
        }
    }

    public final void i0(int i, boolean z, yl7 yl7Var) {
        pc9[] pc9VarArr = this.s;
        fje[] fjeVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) i63.f).setDuration(250L);
                if (yl7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(yl7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                fjeVarArr[0].setVisibility(0);
                fjeVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                fjeVarArr[0].setVisibility(8);
                fjeVarArr[1].setVisibility(0);
                fjeVarArr[1].setText(fj6.M0(2131743192, null) + "\n\n" + fj6.M0(2131743191, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                fjeVarArr[0].setVisibility(8);
                fjeVarArr[1].setVisibility(0);
                fjeVarArr[1].setText(fj6.M0(2131743187, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            pc9VarArr[0].a(this.w == 1, z);
            pc9VarArr[1].a(this.w == 2, z);
            pc9VarArr[2].a(this.w == 3, z);
            h0(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(Context context, String str) {
        s89 s89Var = new s89(context, fj6.M0(2131744971, null), str, fj6.M0(2131746035, null), true);
        s89Var.p1.setImageBitmap(uqb.e(nm.M(60.0f), nm.M(60.0f), nm.z2(null, R.raw.qr_dog)));
        showDialog(s89Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k0() {
        String str;
        tma[] tmaVarArr = this.e;
        ClipData primaryClip = this.L.getPrimaryClip();
        r79 r79Var = null;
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
                        r79Var = r79.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (r79Var != null && r79Var.g()) {
                        this.x = r79Var;
                    }
                }
                r79 r79Var2 = this.x;
                nke nkeVar = this.n;
                if (r79Var2 != null) {
                    if (nkeVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        tmaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (nkeVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    tmaVarArr[2].setVisibility(8);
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

    public final void l0() {
        int v0;
        try {
            int i = 0;
            if (this.b != null && (v0 = yle.v0(null, yle.m8, false)) != this.Q) {
                this.Q = v0;
                nm.z3(this.b, v0);
            }
            if (this.a == null) {
                return;
            }
            yle.t0(yle.B6);
            yle.t0(yle.A6);
            yle.t0(yle.F6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    ane.l(editTextBoldCursor, 34, yle.B6, null);
                    ane.v(this.a[i], yle.A6, null);
                    ane.z(this.a[i], yle.F6, null);
                }
                i++;
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.L.removePrimaryClipChangedListener(this.P);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
        this.L.addPrimaryClipChangedListener(this.P);
        k0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.K) == null || !valueAnimator.isRunning())) {
                ane.X(this.h.getTextView(), this.J ? yle.k6 : yle.t6, null);
            }
            l0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.M) {
            this.a[0].requestFocus();
            nm.J3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
