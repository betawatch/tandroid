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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y29 extends e {
    public float E;
    public float[] F;
    public boolean G;
    public ValueAnimator H;
    public ClipboardManager I;
    public final boolean J;
    public kka K;
    public boolean L;
    public ClipboardManager.OnPrimaryClipChangedListener M;
    public int N;
    public EditTextBoldCursor[] a;
    public w29 b;
    public m96 c;
    public LinearLayout d;
    public eia[] e;
    public frb[] f;
    public nsb h;
    public nsb n;
    public dra r;
    public r79[] s;
    public int w;
    public s29 x;
    public String y;

    public y29() {
        super(null);
        this.e = new eia[3];
        this.f = new frb[2];
        this.s = new r79[3];
        this.E = 1.0f;
        this.F = new float[2];
        this.G = true;
        this.M = new t29(this, (byte) 0);
        this.K = new kka(s29.i);
        this.J = true;
    }

    public final void Z(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        EditTextBoldCursor editTextBoldCursor;
        if (this.h == null || this.r == null || (editTextBoldCursor = (editTextBoldCursorArr = this.a)[0]) == null || editTextBoldCursorArr[1] == null) {
            return;
        }
        boolean z2 = this.w != 3 ? !(editTextBoldCursor.length() == 0 || Utilities.z(this.a[1].getText().toString()).intValue() == 0) : !(TextUtils.isEmpty(g5d.l(editTextBoldCursor.getText().toString())) || g5d.f(this.a[4].getText().toString()) == null);
        if (this.G != z2) {
            ValueAnimator valueAnimator = this.H;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            } else if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.H = ofFloat;
                ofFloat.setDuration(200L);
                this.H.addUpdateListener(new lt7(this, (byte) 26));
            }
            if (z) {
                float[] fArr = this.F;
                fArr[0] = this.E;
                fArr[1] = z2 ? 1.0f : 0.0f;
                this.H.start();
            } else {
                this.E = z2 ? 1.0f : 0.0f;
                uub.X(this.h.getTextView(), z2 ? wtb.q6 : wtb.z6, null);
            }
            this.h.setEnabled(z2);
            this.r.a(z2, z);
            this.G = z2;
        }
    }

    public final void a0(int i, boolean z, mi7 mi7Var) {
        r79[] r79VarArr = this.s;
        frb[] frbVarArr = this.f;
        if (this.w != i) {
            this.w = i;
            TransitionManager.endTransitions(this.c);
            byte b = 2;
            if (z) {
                TransitionSet duration = new TransitionSet().addTransition(new Fade(2)).addTransition(new ChangeBounds()).addTransition(new Fade(1)).setInterpolator((TimeInterpolator) j63.f).setDuration(250L);
                if (mi7Var != null) {
                    duration.addListener((Transition.TransitionListener) new i7(mi7Var, b));
                }
                TransitionManager.beginDelayedTransition(this.c, duration);
            }
            int i2 = this.w;
            if (i2 == 1) {
                frbVarArr[0].setVisibility(0);
                frbVarArr[1].setVisibility(8);
                ((View) this.a[4].getParent()).setVisibility(8);
                ((View) this.a[3].getParent()).setVisibility(0);
                ((View) this.a[2].getParent()).setVisibility(0);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 2) {
                frbVarArr[0].setVisibility(8);
                frbVarArr[1].setVisibility(0);
                frbVarArr[1].setText(of6.M0(2131743418, null) + "\n\n" + of6.M0(2131743417, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(0);
            } else if (i2 == 3) {
                frbVarArr[0].setVisibility(8);
                frbVarArr[1].setVisibility(0);
                frbVarArr[1].setText(of6.M0(2131743413, null));
                ((View) this.a[4].getParent()).setVisibility(0);
                ((View) this.a[3].getParent()).setVisibility(8);
                ((View) this.a[2].getParent()).setVisibility(8);
                ((View) this.a[1].getParent()).setVisibility(8);
                this.a[1].setText("443");
            }
            r79VarArr[0].a(this.w == 1, z);
            r79VarArr[1].a(this.w == 2, z);
            r79VarArr[2].a(this.w == 3, z);
            Z(z);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.J6));
        hashSet.add(Integer.valueOf(wtb.B6));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.h7));
        hashSet.add(Integer.valueOf(wtb.g7));
        hashSet.add(Integer.valueOf(wtb.d7));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    public final void b0(Context context, String str) {
        t39 t39Var = new t39(context, of6.M0(2131745163, null), str, of6.M0(2131746218, null), true);
        t39Var.m1.setImageBitmap(cmb.e(ol.M(60.0f), ol.M(60.0f), ol.w2(null, R.raw.qr_dog)));
        showDialog(t39Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c0() {
        String str;
        eia[] eiaVarArr = this.e;
        ClipData primaryClip = this.I.getPrimaryClip();
        s29 s29Var = null;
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
                        s29Var = s29.d(Uri.parse(str));
                    } catch (Exception unused2) {
                    }
                    if (s29Var != null && s29Var.g()) {
                        this.x = s29Var;
                    }
                }
                s29 s29Var2 = this.x;
                nsb nsbVar = this.n;
                if (s29Var2 != null) {
                    if (nsbVar.getVisibility() != 0) {
                        this.n.setVisibility(0);
                        eiaVarArr[2].setVisibility(0);
                        return;
                    }
                    return;
                }
                if (nsbVar.getVisibility() != 8) {
                    this.n.setVisibility(8);
                    eiaVarArr[2].setVisibility(8);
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

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        frb[] frbVarArr = this.f;
        kka kkaVar = this.K;
        eia[] eiaVarArr = this.e;
        r79[] r79VarArr = this.s;
        final byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setTitle(of6.M0(2131746318, null));
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        qo5 qo5Var = this.parentLayout;
        final byte b2 = 0;
        if (qo5Var != null && ((ActionBarLayout) qo5Var).T0) {
            this.simpleActionBar.setOccupyStatusBar(false);
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 5));
        this.r = this.simpleActionBar.B(1, of6.M0(2131745661, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        this.c = new m96(context);
        w29 w29Var = new w29(context, this.c, this.resourceProvider, true);
        this.b = w29Var;
        w29Var.setDrawBackground(true);
        this.b.setFillViewport(true);
        this.b.setOverScrollMode(0);
        ol.v3(this.b, wtb.w0(null, wtb.s8, false));
        int i = -1;
        frameLayout.addView(this.b, sye.c(-1.0f, -1));
        this.c.setOrientation(1);
        this.b.addView(this.c, new FrameLayout.LayoutParams(-1, -2));
        View.OnClickListener onClickListener = new View.OnClickListener(this) { // from class: u29
            public final /* synthetic */ y29 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b2;
                y29 y29Var = this.b;
                switch (b3) {
                    case 0:
                        y29Var.a0(s29.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        s29 s29Var = y29Var.x;
                        if (s29Var != null) {
                            int i2 = s29Var.a;
                            int i3 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr = y29Var.a;
                                if (i3 >= editTextBoldCursorArr.length) {
                                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                                    y29Var.a0(i2, true, new mi7(y29Var, i2, (byte) 11));
                                    break;
                                } else {
                                    if ((i2 != 1 || i3 != 4) && (i2 != 2 || (i3 != 2 && i3 != 3))) {
                                        if (i3 == 0) {
                                            str = y29Var.x.b;
                                        } else if (i3 == 1) {
                                            int i4 = y29Var.x.c;
                                            if (i4 != 0) {
                                                str = Integer.toString(i4);
                                            }
                                            str = null;
                                        } else if (i3 == 2) {
                                            str = y29Var.x.d;
                                        } else if (i3 == 3) {
                                            str = y29Var.x.e;
                                        } else {
                                            if (i3 == 4) {
                                                str = y29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            y29Var.a[i3].setText((CharSequence) null);
                                        } else {
                                            try {
                                                y29Var.a[i3].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                y29Var.a[i3].setText(str);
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
            int f = s29.f(i2);
            r79 r79Var = new r79(context, null);
            r79VarArr[i2] = r79Var;
            uub.R(r79Var, wtb.L0(true), uub.M(wtb.d6), uub.M(wtb.i6), null);
            r79VarArr[i2].setTag(Integer.valueOf(i2));
            if (i2 == 0) {
                r79VarArr[i2].c(of6.M0(2131743423, null), f == this.w, true);
            } else if (i2 == 1) {
                r79VarArr[i2].c(of6.M0(2131743420, null), f == this.w, true);
            } else {
                r79VarArr[i2].c(of6.M0(2131743414, null), f == this.w, false);
            }
            this.c.addView(r79VarArr[i2], sye.o(-1, 50));
            r79VarArr[i2].setOnClickListener(onClickListener);
            i2++;
            i = -1;
        }
        eia eiaVar = new eia(context, (cn9) null);
        eiaVarArr[0] = eiaVar;
        this.c.addView(eiaVar, sye.o(i, -2));
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        linearLayout.setOrientation(1);
        this.d.setElevation(ol.M(1.0f));
        this.d.setOutlineProvider(null);
        int i3 = -1;
        this.c.addView(this.d, sye.o(-1, -2));
        int i4 = 5;
        this.a = new EditTextBoldCursor[5];
        int i5 = 0;
        while (i5 < i4) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.d.addView(frameLayout2, sye.o(i3, 64));
            this.a[i5] = new EditTextBoldCursor(context);
            this.a[i5].setTag(Integer.valueOf(i5));
            this.a[i5].setTextSize(1, 16.0f);
            uub.A(this.a[i5], wtb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.a[i5];
            int i6 = wtb.G6;
            uub.X(editTextBoldCursor, i6, null);
            this.a[i5].setBackground(null);
            uub.v(this.a[i5], i6, null);
            this.a[i5].setCursorSize(ol.M(20.0f));
            this.a[i5].setCursorWidth(1.5f);
            this.a[i5].setSingleLine(true);
            this.a[i5].setGravity((of6.a0 ? 5 : 3) | 16);
            uub.z(this.a[i5], wtb.L6, null);
            this.a[i5].setTransformHintToHeader(true);
            uub.F(this.a[i5], wtb.k6, wtb.l6, wtb.p7, null);
            if (i5 == 0) {
                this.a[i5].setInputType(524305);
                this.a[i5].addTextChangedListener(new x29(this, (byte) 0));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i5 == 1) {
                    editTextBoldCursorArr[i5].setInputType(2);
                    this.a[i5].addTextChangedListener(new x29(this, (byte) 1));
                } else if (i5 == 3) {
                    editTextBoldCursorArr[i5].setInputType(ds7.M1);
                    this.a[i5].setTypeface(Typeface.DEFAULT);
                    this.a[i5].setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    editTextBoldCursorArr[i5].setInputType(524289);
                }
            }
            if (i5 == 4) {
                this.a[i5].addTextChangedListener(new x29(this, (byte) 2));
            }
            this.a[i5].setImeOptions(268435461);
            if (i5 == 0) {
                this.a[i5].setHintText(of6.M0(2131743432, null));
                this.a[i5].setText(kkaVar.a.b);
            } else if (i5 == 1) {
                this.a[i5].setHintText(of6.M0(2131743427, null));
                this.a[i5].setText(Integer.toString(kkaVar.a.c));
            } else if (i5 == 2) {
                this.a[i5].setHintText(of6.M0(2131743415, null));
                this.a[i5].setText(kkaVar.a.d);
            } else if (i5 == 3) {
                this.a[i5].setHintText(of6.M0(2131743428, null));
                this.a[i5].setText(kkaVar.a.e);
            } else if (i5 == 4) {
                this.a[i5].setHintText(of6.M0(2131743425, null));
                this.a[i5].setText(kkaVar.a.f);
            }
            EditTextBoldCursor editTextBoldCursor2 = this.a[i5];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            this.a[i5].setPadding(0, 0, 0, 0);
            frameLayout2.addView(this.a[i5], sye.d(-1, -1.0f, 51, 17.0f, i5 == 0 ? 12.0f : 0.0f, 17.0f, 0.0f));
            this.a[i5].setOnEditorActionListener(new j(this, (byte) 19));
            i5++;
            i4 = 5;
            i3 = -1;
        }
        for (int i7 = 0; i7 < 2; i7++) {
            frb frbVar = new frb(context);
            frbVarArr[i7] = frbVar;
            if (i7 == 0) {
                frbVar.setText(of6.M0(2131743429, null));
            } else {
                frbVar.setText(of6.M0(2131743418, null) + "\n\n" + of6.M0(2131743417, null));
                frbVarArr[i7].setVisibility(8);
            }
            this.c.addView(frbVarArr[i7], sye.o(-1, -2));
        }
        nsb nsbVar = new nsb(this.fragmentView.getContext());
        this.n = nsbVar;
        eg0 L0 = wtb.L0(true);
        int i8 = wtb.d6;
        qub M = uub.M(i8);
        int i9 = wtb.i6;
        qub M2 = uub.M(i9);
        nsbVar.setBackground(L0);
        uub.j(nsbVar, L0, M, M2, null);
        this.n.b(of6.M0(2131747148, null), false);
        TextView textView = this.n.getTextView();
        int i10 = wtb.q6;
        uub.X(textView, i10, null);
        this.n.setOnClickListener(new View.OnClickListener(this) { // from class: u29
            public final /* synthetic */ y29 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str;
                byte b3 = b;
                y29 y29Var = this.b;
                switch (b3) {
                    case 0:
                        y29Var.a0(s29.f(((Integer) view.getTag()).intValue()), true, null);
                        break;
                    default:
                        s29 s29Var = y29Var.x;
                        if (s29Var != null) {
                            int i22 = s29Var.a;
                            int i32 = 0;
                            while (true) {
                                EditTextBoldCursor[] editTextBoldCursorArr2 = y29Var.a;
                                if (i32 >= editTextBoldCursorArr2.length) {
                                    EditTextBoldCursor editTextBoldCursor3 = editTextBoldCursorArr2[0];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    y29Var.a0(i22, true, new mi7(y29Var, i22, (byte) 11));
                                    break;
                                } else {
                                    if ((i22 != 1 || i32 != 4) && (i22 != 2 || (i32 != 2 && i32 != 3))) {
                                        if (i32 == 0) {
                                            str = y29Var.x.b;
                                        } else if (i32 == 1) {
                                            int i42 = y29Var.x.c;
                                            if (i42 != 0) {
                                                str = Integer.toString(i42);
                                            }
                                            str = null;
                                        } else if (i32 == 2) {
                                            str = y29Var.x.d;
                                        } else if (i32 == 3) {
                                            str = y29Var.x.e;
                                        } else {
                                            if (i32 == 4) {
                                                str = y29Var.x.f;
                                            }
                                            str = null;
                                        }
                                        if (TextUtils.isEmpty(str)) {
                                            y29Var.a[i32].setText((CharSequence) null);
                                        } else {
                                            try {
                                                y29Var.a[i32].setText(URLDecoder.decode(str, "UTF-8"));
                                            } catch (UnsupportedEncodingException unused) {
                                                y29Var.a[i32].setText(str);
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
        this.c.addView(this.n, 0, sye.o(-1, -2));
        this.n.setVisibility(8);
        eia eiaVar2 = new eia(this.fragmentView.getContext(), (cn9) null);
        eiaVarArr[2] = eiaVar2;
        this.c.addView(eiaVar2, 1, sye.o(-1, -2));
        eiaVarArr[2].setVisibility(8);
        nsb nsbVar2 = new nsb(context);
        this.h = nsbVar2;
        eg0 L02 = wtb.L0(true);
        qub M3 = uub.M(i8);
        qub M4 = uub.M(i9);
        nsbVar2.setBackground(L02);
        uub.j(nsbVar2, L02, M3, M4, null);
        this.h.b(of6.M0(2131745174, null), false);
        uub.X(this.h.getTextView(), i10, null);
        this.c.addView(this.h, sye.o(-1, -2));
        this.h.setOnClickListener(new v29(this, context, b2));
        eia eiaVar3 = new eia(context, (cn9) null);
        eiaVarArr[1] = eiaVar3;
        this.c.addView(eiaVar3, sye.o(-1, -2));
        this.I = (ClipboardManager) context.getSystemService("clipboard");
        this.G = true;
        this.E = 1.0f;
        Z(false);
        this.w = 0;
        a0(kkaVar.a.a, false, null);
        this.x = null;
        this.y = null;
        c0();
        return this.fragmentView;
    }

    public final void d0() {
        int w0;
        try {
            int i = 0;
            if (this.b != null && (w0 = wtb.w0(null, wtb.s8, false)) != this.N) {
                this.N = w0;
                ol.v3(this.b, w0);
            }
            if (this.a == null) {
                return;
            }
            wtb.u0(wtb.H6);
            wtb.u0(wtb.G6);
            wtb.u0(wtb.L6);
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    uub.l(editTextBoldCursor, 34, wtb.H6, null);
                    uub.v(this.a[i], wtb.G6, null);
                    uub.z(this.a[i], wtb.L6, null);
                }
                i++;
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final x3a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.b, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.s8));
        arrayList.add(new wub(this.d, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        for (int i = 0; i < this.s.length; i++) {
        }
        if (this.a != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.a;
                if (i2 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new wub(editTextBoldCursorArr[i2], TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.H6));
                arrayList.add(new wub(this.a[i2], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.L6));
                i2++;
            }
        } else {
            arrayList.add(new wub((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G6));
            arrayList.add(new wub((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.H6));
        }
        arrayList.add(new wub((View) null, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.d6));
        int i3 = 0;
        while (true) {
            eia[] eiaVarArr = this.e;
            if (i3 >= eiaVarArr.length) {
                break;
            }
            eia eiaVar = eiaVarArr[i3];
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
        ol.W2(getParentActivity(), this.classGuid);
        this.I.addPrimaryClipChangedListener(this.M);
        c0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        ValueAnimator valueAnimator;
        try {
            super.onThemeColorsChanged();
            if (this.h != null && ((valueAnimator = this.H) == null || !valueAnimator.isRunning())) {
                uub.X(this.h.getTextView(), this.G ? wtb.q6 : wtb.z6, null);
            }
            d0();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && !z2 && this.J) {
            this.a[0].requestFocus();
            ol.F3(this.a[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
