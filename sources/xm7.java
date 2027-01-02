// default package

import android.content.ContentProviderOperation;
import android.content.Context;
import android.content.OperationApplicationException;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import android.os.Vibrator;
import android.provider.ContactsContract;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import j$.util.Comparator$-CC;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xm7 extends ny0 implements AdapterView.OnItemSelectedListener {
    public String A1;
    public boolean B1;
    public String C1;
    public String D1;
    public final e E1;
    public final int F1;
    public final wm7 G1;
    public final View H1;
    public final wm7 I1;
    public final ImageView J1;
    public final cg2 K1;
    public final TextView L1;
    public final LinearLayout M1;
    public int N1;
    public final fy0 O1;
    public final TextView P1;
    public final RadialProgressView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public String T1;
    public int U1;
    public int V1;
    public boolean W1;
    public final LinearLayout k1;
    public final vx7 l1;
    public final vx7 m1;
    public final FrameLayout n1;
    public final View o1;
    public final e61 p1;
    public final vx7 q1;
    public final wx7 r1;
    public final x76 s1;
    public final ArrayList t1;
    public final HashMap u1;
    public final HashMap v1;
    public boolean w1;
    public boolean x1;
    public boolean y1;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:57:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x069b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0698 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x06aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xm7(e eVar, Context context) {
        super(context, true);
        String str;
        String str2;
        int i;
        ox2 ox2Var;
        TelephonyManager telephonyManager;
        final byte b = 1;
        this.t1 = new ArrayList();
        this.u1 = new HashMap();
        this.v1 = new HashMap();
        this.U1 = -1;
        D();
        this.y = true;
        this.R0 = true;
        this.F1 = ConnectionsManager.generateClassGuid();
        this.E1 = eVar;
        Context context2 = getContext();
        int i2 = 4;
        final char c = 4;
        new fw2(context2, 1).setVisibility(4);
        ScrollView scrollView = new ScrollView(context2);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.k1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        this.k1.setOrientation(1);
        scrollView.addView(this.k1, f2i.x(-1, -2, 51));
        this.k1.setOnTouchListener(new a42((byte) 10));
        FrameLayout frameLayout = new FrameLayout(context2);
        this.k1.addView(frameLayout, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        vx7 vx7Var = new vx7(context2);
        this.l1 = vx7Var;
        vx7Var.getEditText().setInputType(49152);
        this.l1.getEditText().setImeOptions(5);
        this.l1.setHint(md6.M0(2131750612, null));
        if (this.C1 != null) {
            this.l1.getEditText().setText(this.C1);
            this.C1 = null;
        }
        frameLayout.addView(this.l1, f2i.d(-1, 58.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.l1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: tm7
            public final /* synthetic */ xm7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b3 = b;
                xm7 xm7Var = this.b;
                switch (b3) {
                    case 0:
                        if (i3 == 5) {
                            xm7Var.G1.requestFocus();
                            wm7 wm7Var = xm7Var.G1;
                            wm7Var.setSelection(wm7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            xm7Var.m1.requestFocus();
                            xm7Var.m1.getEditText().setSelection(xm7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            xm7Var.G1.requestFocus();
                            wm7 wm7Var2 = xm7Var.G1;
                            wm7Var2.setSelection(wm7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            xm7Var.I1.requestFocus();
                            wm7 wm7Var3 = xm7Var.I1;
                            wm7Var3.setSelection(wm7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            xm7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        vx7 vx7Var2 = new vx7(context2);
        this.m1 = vx7Var2;
        vx7Var2.setBackground(null);
        this.m1.getEditText().setInputType(49152);
        this.m1.getEditText().setImeOptions(5);
        this.m1.setHint(md6.M0(2131748668, null));
        if (this.D1 != null) {
            this.m1.getEditText().setText(this.D1);
            this.D1 = null;
        }
        frameLayout.addView(this.m1, f2i.d(-1, 58.0f, 51, 0.0f, 68.0f, 0.0f, 0.0f));
        final byte b3 = 2;
        this.m1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: tm7
            public final /* synthetic */ xm7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b32 = b3;
                xm7 xm7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i3 == 5) {
                            xm7Var.G1.requestFocus();
                            wm7 wm7Var = xm7Var.G1;
                            wm7Var.setSelection(wm7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            xm7Var.m1.requestFocus();
                            xm7Var.m1.getEditText().setSelection(xm7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            xm7Var.G1.requestFocus();
                            wm7 wm7Var2 = xm7Var.G1;
                            wm7Var2.setSelection(wm7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            xm7Var.I1.requestFocus();
                            wm7 wm7Var3 = xm7Var.I1;
                            wm7Var3.setSelection(wm7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            xm7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        wx7 wx7Var = new wx7(context2, null);
        this.r1 = wx7Var;
        wx7Var.addView(linearLayout2, f2i.d(-1, -2.0f, 16, 4.0f, 8.0f, 16.0f, 8.0f));
        this.r1.setText(md6.M0(2131746822, null));
        this.k1.addView(this.r1, f2i.k(0.0f, 12.0f, 0.0f, 6.0f, -1, 58));
        x76 x76Var = new x76(context2, null);
        this.s1 = x76Var;
        x76Var.setTextSize(1, 12.0f);
        fwe.X(this.s1, eve.s6, this.K0);
        fwe.G(this.s1, eve.Rc, this.K0);
        this.k1.addView(this.s1, f2i.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context2);
        fy0 fy0Var = new fy0(context2, (byte) 5);
        this.O1 = fy0Var;
        fy0Var.setTextSize(1, 16.0f);
        this.O1.setFocusable(false);
        this.O1.setGravity(17);
        final byte b4 = 2;
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: sm7
            public final /* synthetic */ xm7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = b4;
                xm7 xm7Var = this.b;
                switch (b5) {
                    case 0:
                        xm7Var.dismiss();
                        hb1.r0(LaunchActivity.N1, 1, new mq6(xm7Var, (byte) 5));
                        break;
                    case 1:
                        e eVar2 = xm7Var.E1;
                        if (!xm7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (xm7Var.l1.getEditText().length() != 0) {
                                if (xm7Var.G1.length() != 0) {
                                    if (xm7Var.I1.length() != 0) {
                                        if (!xm7Var.K1.a.q) {
                                            xm7Var.z0();
                                            break;
                                        } else {
                                            s6i.c(R.raw.permission_request_contacts, 2131746839, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new w57(xm7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        pm.E3(xm7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    pm.E3(xm7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                pm.E3(xm7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        sx2 sx2Var = new sx2(null, true);
                        sx2Var.r = new vm7(xm7Var, (byte) 0);
                        xm7Var.E1.showAsSheet(sx2Var);
                        break;
                    default:
                        xm7Var.K1.a(!r6.a.q, true);
                        xm7Var.F0(true);
                        break;
                }
            }
        });
        int M = pm.M(6.0f);
        int i3 = eve.c6;
        int v0 = eve.v0(null, i3, false);
        km9 h0 = eve.h0(M, M, M, M, 0, v0, v0);
        bwe M2 = fwe.M(i3);
        frameLayout2.setBackground(h0);
        fwe.j(frameLayout2, h0, null, M2, null);
        frameLayout2.addView(this.O1, f2i.e(-1, -2, 16));
        linearLayout2.addView(frameLayout2, f2i.o(42, -1));
        TextView textView = new TextView(context2);
        this.S1 = textView;
        textView.setText("+");
        this.S1.setTextSize(1, 16.0f);
        this.S1.setFocusable(false);
        linearLayout2.addView(this.S1, f2i.o(-2, -2));
        wm7 wm7Var = new wm7(this, context2, b2);
        this.G1 = wm7Var;
        int i4 = eve.A6;
        fwe.X(wm7Var, i4, null);
        this.G1.setInputType(3);
        this.G1.setCursorSize(pm.M(20.0f));
        this.G1.setCursorWidth(1.5f);
        this.G1.setPadding(pm.M(10.0f), 0, 0, 0);
        this.G1.setTextSize(1, 16.0f);
        this.G1.setMaxLines(1);
        this.G1.setGravity(19);
        this.G1.setImeOptions(268435461);
        this.G1.setBackground(null);
        this.G1.setContentDescription(md6.M0(2131748346, null));
        linearLayout2.addView(this.G1, f2i.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        this.G1.addTextChangedListener(new jx4(this, (byte) 13));
        final byte b5 = 3;
        this.G1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: tm7
            public final /* synthetic */ xm7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = b5;
                xm7 xm7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            xm7Var.G1.requestFocus();
                            wm7 wm7Var2 = xm7Var.G1;
                            wm7Var2.setSelection(wm7Var2.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            xm7Var.m1.requestFocus();
                            xm7Var.m1.getEditText().setSelection(xm7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            xm7Var.G1.requestFocus();
                            wm7 wm7Var22 = xm7Var.G1;
                            wm7Var22.setSelection(wm7Var22.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            xm7Var.I1.requestFocus();
                            wm7 wm7Var3 = xm7Var.I1;
                            wm7Var3.setSelection(wm7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            xm7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.H1 = new View(context2);
        LinearLayout.LayoutParams k = f2i.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, pm.M(0.5f));
        linearLayout2.addView(this.H1, k);
        wm7 wm7Var2 = new wm7(this, context2, b);
        this.I1 = wm7Var2;
        fwe.X(wm7Var2, i4, null);
        this.I1.setInputType(3);
        this.I1.setPadding(0, 0, 0, 0);
        this.I1.setCursorSize(pm.M(20.0f));
        this.I1.setCursorWidth(1.5f);
        this.I1.setTextSize(1, 16.0f);
        this.I1.setMaxLines(1);
        this.I1.setGravity(19);
        this.I1.setImeOptions(268435461);
        this.I1.setBackground(null);
        this.I1.setContentDescription(md6.M0(2131746822, null));
        linearLayout2.addView(this.I1, f2i.o(-1, 36));
        this.I1.addTextChangedListener(new lj2(this, (byte) 2));
        this.I1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: tm7
            public final /* synthetic */ xm7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b32 = c;
                xm7 xm7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            xm7Var.G1.requestFocus();
                            wm7 wm7Var22 = xm7Var.G1;
                            wm7Var22.setSelection(wm7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            xm7Var.m1.requestFocus();
                            xm7Var.m1.getEditText().setSelection(xm7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            xm7Var.G1.requestFocus();
                            wm7 wm7Var222 = xm7Var.G1;
                            wm7Var222.setSelection(wm7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            xm7Var.I1.requestFocus();
                            wm7 wm7Var3 = xm7Var.I1;
                            wm7Var3.setSelection(wm7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            xm7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        ImageView imageView = new ImageView(context2);
        this.J1 = imageView;
        imageView.setScaleX(0.5f);
        this.J1.setScaleY(0.5f);
        this.J1.setAlpha(0.0f);
        this.r1.addView(this.J1, f2i.d(24, 24.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        cg2 cg2Var = new cg2(21, this.K0, context2);
        this.K1 = cg2Var;
        cg2Var.b(eve.b7, eve.d7, eve.e7);
        this.K1.setDrawUnchecked(true);
        this.K1.a(false, false);
        this.K1.setDrawBackgroundAsArc(10);
        TextView textView2 = new TextView(context2);
        this.L1 = textView2;
        fwe.X(textView2, i4, this.K0);
        this.L1.setTextSize(1, 14.0f);
        this.L1.setText(md6.M0(2131754438, null));
        LinearLayout linearLayout3 = new LinearLayout(context2);
        this.M1 = linearLayout3;
        linearLayout3.setOrientation(0);
        this.M1.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        this.M1.addView(this.K1, f2i.t(21, 21, 16, 0, 0, 9, 0));
        this.M1.addView(this.L1, f2i.r(-2, -2, 16));
        final byte b6 = 3;
        this.M1.setOnClickListener(new View.OnClickListener(this) { // from class: sm7
            public final /* synthetic */ xm7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b6;
                xm7 xm7Var = this.b;
                switch (b52) {
                    case 0:
                        xm7Var.dismiss();
                        hb1.r0(LaunchActivity.N1, 1, new mq6(xm7Var, (byte) 5));
                        break;
                    case 1:
                        e eVar2 = xm7Var.E1;
                        if (!xm7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (xm7Var.l1.getEditText().length() != 0) {
                                if (xm7Var.G1.length() != 0) {
                                    if (xm7Var.I1.length() != 0) {
                                        if (!xm7Var.K1.a.q) {
                                            xm7Var.z0();
                                            break;
                                        } else {
                                            s6i.c(R.raw.permission_request_contacts, 2131746839, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new w57(xm7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        pm.E3(xm7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    pm.E3(xm7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                pm.E3(xm7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        sx2 sx2Var = new sx2(null, true);
                        sx2Var.r = new vm7(xm7Var, (byte) 0);
                        xm7Var.E1.showAsSheet(sx2Var);
                        break;
                    default:
                        xm7Var.K1.a(!r6.a.q, true);
                        xm7Var.F0(true);
                        break;
                }
            }
        });
        this.M1.setTranslationY(pm.M(-21.33f));
        this.M1.setPivotX(0.0f);
        bai.b(this.M1, 0.0125f, 1.2f);
        fwe.R(this.M1, eve.W(eve.u0(i3, this.K0), 6, 6), null, fwe.M(i3), this.K0);
        this.k1.addView(this.M1, f2i.k(0.0f, 5.0f, 0.0f, 0.0f, -2, -2));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n1 = frameLayout3;
        frameLayout3.setTranslationY(pm.M(-10.665f));
        this.k1.addView(this.n1, f2i.k(0.0f, 6.0f, 0.0f, -6.0f, -1, -2));
        View view = new View(context2);
        this.o1 = view;
        fwe.h(eve.X6, this.K0, view);
        this.n1.addView(this.o1, f2i.d(-1, 1.0f / pm.p, 48, 0.0f, 6.0f, 0.0f, 0.0f));
        e61 e61Var = new e61(this.K0, context2, false);
        this.p1 = e61Var;
        e61Var.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("QR");
        spannableStringBuilder.setSpan(new jm2(R.drawable.header_qr_24, 0), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) md6.M0(2131754441, null));
        this.p1.i(spannableStringBuilder, false, true);
        this.p1.setOnClickListener(new View.OnClickListener(this) { // from class: sm7
            public final /* synthetic */ xm7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b2;
                xm7 xm7Var = this.b;
                switch (b52) {
                    case 0:
                        xm7Var.dismiss();
                        hb1.r0(LaunchActivity.N1, 1, new mq6(xm7Var, (byte) 5));
                        break;
                    case 1:
                        e eVar2 = xm7Var.E1;
                        if (!xm7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (xm7Var.l1.getEditText().length() != 0) {
                                if (xm7Var.G1.length() != 0) {
                                    if (xm7Var.I1.length() != 0) {
                                        if (!xm7Var.K1.a.q) {
                                            xm7Var.z0();
                                            break;
                                        } else {
                                            s6i.c(R.raw.permission_request_contacts, 2131746839, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new w57(xm7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        pm.E3(xm7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    pm.E3(xm7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                pm.E3(xm7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        sx2 sx2Var = new sx2(null, true);
                        sx2Var.r = new vm7(xm7Var, (byte) 0);
                        xm7Var.E1.showAsSheet(sx2Var);
                        break;
                    default:
                        xm7Var.K1.a(!r6.a.q, true);
                        xm7Var.F0(true);
                        break;
                }
            }
        });
        this.n1.addView(this.p1, f2i.d(-1, 48.0f, 48, 0.0f, 12.0f, 0.0f, 0.0f));
        vx7 vx7Var3 = new vx7(context2);
        this.q1 = vx7Var3;
        vx7Var3.setBackground(null);
        this.q1.getEditText().setInputType(49152);
        this.q1.getEditText().setImeOptions(5);
        this.q1.setHint(md6.M0(2131746181, null));
        this.n1.addView(this.q1, f2i.d(-1, 58.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        this.q1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: tm7
            public final /* synthetic */ xm7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView22, int i32, KeyEvent keyEvent) {
                byte b32 = b2;
                xm7 xm7Var = this.b;
                switch (b32) {
                    case 0:
                        if (i32 == 5) {
                            xm7Var.G1.requestFocus();
                            wm7 wm7Var22 = xm7Var.G1;
                            wm7Var22.setSelection(wm7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            xm7Var.m1.requestFocus();
                            xm7Var.m1.getEditText().setSelection(xm7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            xm7Var.G1.requestFocus();
                            wm7 wm7Var222 = xm7Var.G1;
                            wm7Var222.setSelection(wm7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            xm7Var.I1.requestFocus();
                            wm7 wm7Var3 = xm7Var.I1;
                            wm7Var3.setSelection(wm7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            xm7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        F0(false);
        HashMap hashMap = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                ox2 ox2Var2 = new ox2();
                ox2Var2.a = split[2];
                ox2Var2.c = split[0];
                ox2Var2.d = split[1];
                this.t1.add(0, ox2Var2);
                List list = (List) this.u1.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.u1;
                    String str3 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(ox2Var2);
                if (split.length > 3) {
                    this.v1.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        Collections.sort(this.t1, Comparator$-CC.comparing(new p10((byte) 15)));
        if (TextUtils.isEmpty(this.A1)) {
            try {
                telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
            if (telephonyManager != null) {
                str = telephonyManager.getSimCountryIso().toUpperCase();
                if (str != null && (str2 = (String) hashMap.get(str)) != null) {
                    i = 0;
                    while (true) {
                        if (i < this.t1.size()) {
                            ox2Var = null;
                            break;
                        } else {
                            if (Objects.equals(((ox2) this.t1.get(i)).a, str2)) {
                                ox2Var = (ox2) this.t1.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                    if (ox2Var != null) {
                        this.G1.setText(ox2Var.c);
                    }
                }
                if (this.G1.length() == 0) {
                    this.I1.setHintText((String) null);
                }
            }
            str = null;
            if (str != null) {
                i = 0;
                while (true) {
                    if (i < this.t1.size()) {
                    }
                    i++;
                }
                if (ox2Var != null) {
                }
            }
            if (this.G1.length() == 0) {
            }
        } else {
            w8d f = this.E1.getUserConfig().f();
            if (this.A1.startsWith("+")) {
                this.G1.setText(this.A1.substring(1));
            } else if (this.B1 || f == null || TextUtils.isEmpty(f.phone)) {
                this.G1.setText(this.A1);
            } else {
                String str4 = f.phone;
                while (true) {
                    if (i2 < 1) {
                        break;
                    }
                    String substring = str4.substring(0, i2);
                    if (((List) this.u1.get(substring)) != null) {
                        this.G1.setText(substring);
                        break;
                    }
                    i2--;
                }
                this.I1.setText(this.A1);
            }
            this.A1 = null;
        }
        this.R1 = new FrameLayout(getContext());
        TextView textView3 = new TextView(context2);
        this.P1 = textView3;
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        this.P1.setGravity(17);
        this.P1.setLines(1);
        this.P1.setSingleLine(true);
        this.P1.setText(md6.M0(2131751674, null));
        TextView textView4 = this.P1;
        e eVar2 = this.E1;
        int i5 = eve.Bi;
        textView4.setTextColor(eVar2.getThemedColor(i5));
        this.P1.setTextSize(1, 15.0f);
        this.P1.setTypeface(pm.o());
        bai.b(this.R1, 0.02f, 1.2f);
        RadialProgressView radialProgressView = new RadialProgressView(context2, null);
        this.Q1 = radialProgressView;
        radialProgressView.setSize(pm.M(20.0f));
        this.Q1.setProgressColor(this.E1.getThemedColor(i5));
        this.R1.addView(this.P1, f2i.c(-1.0f, -1));
        this.R1.addView(this.Q1, f2i.e(40, 40, 17));
        this.k1.addView(this.R1, f2i.t(-1, 48, 0, 0, 8, 0, 4));
        pm.Y3(this.P1, true, 1.0f, true, false);
        pm.Y3(this.Q1, false, 1.0f, true, false);
        this.R1.setBackground(wue.e(this.E1.getThemedColor(eve.xi), 24.0f));
        this.R1.setOnClickListener(new View.OnClickListener(this) { // from class: sm7
            public final /* synthetic */ xm7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b;
                xm7 xm7Var = this.b;
                switch (b52) {
                    case 0:
                        xm7Var.dismiss();
                        hb1.r0(LaunchActivity.N1, 1, new mq6(xm7Var, (byte) 5));
                        break;
                    case 1:
                        e eVar22 = xm7Var.E1;
                        if (!xm7Var.z1 && eVar22 != null && eVar22.getParentActivity() != null) {
                            if (xm7Var.l1.getEditText().length() != 0) {
                                if (xm7Var.G1.length() != 0) {
                                    if (xm7Var.I1.length() != 0) {
                                        if (!xm7Var.K1.a.q) {
                                            xm7Var.z0();
                                            break;
                                        } else {
                                            s6i.c(R.raw.permission_request_contacts, 2131746839, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new w57(xm7Var, (byte) 5));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        pm.E3(xm7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    pm.E3(xm7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                pm.E3(xm7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        sx2 sx2Var = new sx2(null, true);
                        sx2Var.r = new vm7(xm7Var, (byte) 0);
                        xm7Var.E1.showAsSheet(sx2Var);
                        break;
                    default:
                        xm7Var.K1.a(!r6.a.q, true);
                        xm7Var.F0(true);
                        break;
                }
            }
        });
        fwe.X(this.S1, eve.A6, null);
        fwe.h(eve.e6, null, this.H1);
        this.Q = scrollView;
        this.R = md6.M0(2131747877, null);
        this.S = true;
    }

    public static String A0(LaunchActivity launchActivity, w8d w8dVar, String str) {
        HashMap hashMap = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(launchActivity.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                hashMap.put(split[0], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        if (!str.startsWith("+")) {
            if (w8dVar == null || TextUtils.isEmpty(w8dVar.phone)) {
                return "+".concat(str);
            }
            String str2 = w8dVar.phone;
            for (int i = 4; i >= 1; i--) {
                String substring = str2.substring(0, i);
                if (((String) hashMap.get(substring)) != null) {
                    return tm6.p("+", substring, str);
                }
            }
        }
        return str;
    }

    public final void B0(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        fy0 fy0Var = this.O1;
        if (isEmpty) {
            ViewPropertyAnimator animate = fy0Var.animate();
            q33 q33Var = q33.f;
            animate.setInterpolator(q33Var).translationY(pm.M(30.0f)).setDuration(150L);
            this.S1.animate().setInterpolator(q33Var).translationX(-pm.M(30.0f)).setDuration(150L);
            this.G1.animate().setInterpolator(q33Var).translationX(-pm.M(30.0f)).setDuration(150L);
            return;
        }
        fy0Var.animate().setInterpolator(pm.H).translationY(0.0f).setDuration(350L).start();
        ViewPropertyAnimator animate2 = this.S1.animate();
        q33 q33Var2 = q33.f;
        animate2.setInterpolator(q33Var2).translationX(0.0f).setDuration(150L);
        this.G1.animate().setInterpolator(q33Var2).translationX(0.0f).setDuration(150L);
        this.O1.setText(charSequence);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r8 != (-1)) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(String str, ox2 ox2Var) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = md6.E0(ox2Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0);
        }
        int i2 = 0;
        B0(lw3.m(spannableStringBuilder, this.O1.getPaint().getFontMetricsInt(), false, null, 0));
        this.N1 = -1;
        wm7 wm7Var = this.I1;
        String replace = wm7Var.getText() != null ? wm7Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.v1;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.N1 != -1) {
                int selectionStart = wm7Var.getSelectionStart();
                int selectionEnd = wm7Var.getSelectionEnd();
                wm7Var.setHintText((String) null);
                wm7Var.setSelection(selectionStart, selectionEnd);
                this.N1 = -1;
                return;
            }
            return;
        }
        List list = (List) hashMap.get(str);
        if (!replace.isEmpty()) {
            i = 0;
            while (i < list.size()) {
                if (replace.startsWith(((String) list.get(i)).replace(" ", "").replace("X", "").replace("0", ""))) {
                    break;
                } else {
                    i++;
                }
            }
        }
        i = -1;
        if (i == -1) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                String str2 = (String) list.get(i3);
                if (str2.startsWith("X") || str2.startsWith("0")) {
                    i = i3;
                    break;
                }
            }
        }
        i2 = i;
        if (this.N1 != i2) {
            String str3 = (String) ((List) hashMap.get(str)).get(i2);
            int selectionStart2 = wm7Var.getSelectionStart();
            int selectionEnd2 = wm7Var.getSelectionEnd();
            wm7Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            wm7Var.setSelection(selectionStart2, selectionEnd2);
            this.N1 = i2;
        }
    }

    public final void D0(String str, boolean z) {
        this.A1 = str;
        this.B1 = z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        w8d f = yhf.h(this.a).f();
        if (this.A1.startsWith("+")) {
            this.G1.setText(this.A1.substring(1));
        } else if (this.B1 || f == null || TextUtils.isEmpty(f.phone)) {
            this.G1.setText(this.A1);
        } else {
            String str2 = f.phone;
            int i = 4;
            while (true) {
                if (i >= 1) {
                    List list = (List) this.u1.get(str2.substring(0, i));
                    if (list == null || list.size() <= 0) {
                        i--;
                    } else {
                        String str3 = ((ox2) list.get(0)).c;
                        this.G1.setText(str3);
                        if (str3.endsWith("0") && this.A1.startsWith("0")) {
                            this.A1 = this.A1.substring(1);
                        }
                    }
                } else {
                    Context context = a.b;
                    String upperCase = context != null ? ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US) : Locale.getDefault().getCountry();
                    this.G1.setText(upperCase);
                    if (upperCase.endsWith("0") && this.A1.startsWith("0")) {
                        this.A1 = this.A1.substring(1);
                    }
                }
            }
            this.I1.setText(this.A1);
        }
        this.A1 = null;
    }

    public final void E0(boolean z) {
        ViewPropertyAnimator translationY = this.M1.animate().translationY(z ? -pm.M(21.33f) : 0.0f);
        q33 q33Var = q33.h;
        qm8.u(translationY, q33Var, 420L);
        this.n1.animate().translationY(z ? -pm.M(10.665f) : 0.0f).setInterpolator(q33Var).setDuration(420L).start();
    }

    public final void F0(boolean z) {
        boolean z2 = this.K1.a.q;
        final boolean z3 = !z2;
        e61 e61Var = this.p1;
        if (!z) {
            e61Var.animate().cancel();
            this.p1.setVisibility(!z2 ? 0 : 4);
            this.p1.setAlpha(!z2 ? 1.0f : 0.0f);
            this.o1.animate().cancel();
            this.o1.setVisibility(!z2 ? 0 : 8);
            this.o1.setAlpha(!z2 ? 1.0f : 0.0f);
            this.q1.animate().cancel();
            this.q1.setVisibility(z2 ? 0 : 4);
            this.q1.setAlpha(z2 ? 1.0f : 0.0f);
            return;
        }
        e61Var.setVisibility(0);
        ViewPropertyAnimator alpha = this.p1.animate().alpha(!z2 ? 1.0f : 0.0f);
        q33 q33Var = q33.h;
        final byte b = 0;
        alpha.setInterpolator(q33Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: um7
            public final /* synthetic */ xm7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z4 = z3;
                xm7 xm7Var = this.b;
                switch (b2) {
                    case 0:
                        if (!z4) {
                            xm7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            xm7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            xm7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.o1.setVisibility(0);
        final byte b2 = 1;
        this.o1.animate().alpha(!z2 ? 1.0f : 0.0f).setInterpolator(q33Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: um7
            public final /* synthetic */ xm7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z4 = z3;
                xm7 xm7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            xm7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            xm7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            xm7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.q1.setVisibility(0);
        final byte b3 = 2;
        this.q1.animate().alpha(z2 ? 1.0f : 0.0f).setInterpolator(q33Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: um7
            public final /* synthetic */ xm7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                boolean z4 = z3;
                xm7 xm7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            xm7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            xm7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            xm7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
    }

    public final void G0(String str) {
        if (this.U1 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.U1, true);
            this.U1 = -1;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        x76 x76Var = this.s1;
        ImageView imageView = this.J1;
        if (isEmpty) {
            qm8.u(imageView.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f), q33.h, 420L);
            x76Var.setText("");
            E0(true);
            return;
        }
        qm8.u(imageView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), q33.h, 420L);
        imageView.setImageDrawable(new qh2(pm.M(30.0f), pm.M(3.0f), eve.u0(eve.g5, this.K0)));
        x76Var.setText("");
        E0(true);
        m55 m55Var = new m55((Object) this, (Object) str, (byte) 13);
        ppb ppbVar = (ppb) wu2.r(this.a).o0.get(x98.i(str, false));
        if (ppbVar == null) {
            r5e r5eVar = new r5e();
            r5eVar.phone = x98.i(str, false);
            this.U1 = ConnectionsManager.getInstance(this.a).sendRequest(r5eVar, new c87(this, m55Var, (byte) 2));
        } else {
            w8d b2 = rd7.w1(this.a).b2(Long.valueOf(ppbVar.user_id));
            if (b2 != null) {
                m55Var.a(b2);
            } else {
                hg7.c0(this.a).a.b(new ka7(this, ppbVar, m55Var, (byte) 15));
            }
        }
    }

    public final void H0() {
        String replaceAll = (this.G1.getText().toString() + this.I1.getText().toString()).replaceAll("[^\\d]+", "");
        boolean z = false;
        for (int min = Math.min(3, replaceAll.length()); min >= 0; min--) {
            String substring = replaceAll.substring(0, min);
            List list = (List) this.u1.get(substring);
            if (list != null && !list.isEmpty()) {
                List list2 = (List) this.v1.get(substring);
                if (list2 != null && !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (replaceAll.length() - min >= ((String) it.next()).replace(" ", "").length()) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            if (z) {
                break;
            }
        }
        String str = this.T1;
        if (z) {
            if (TextUtils.equals(str, replaceAll)) {
                return;
            }
            this.T1 = replaceAll;
            G0(replaceAll);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.T1 = null;
        G0(null);
    }

    @Override // ny0
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        int i = eve.A6;
        arrayList.add(new hwe(this.l1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(this.m1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i));
        int i2 = eve.e6;
        arrayList.add(new hwe(this.G1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        int i3 = eve.f6;
        arrayList.add(new hwe(this.G1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i3));
        arrayList.add(new hwe(this.I1, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.B6));
        arrayList.add(new hwe(this.I1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(this.I1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, i3));
        return arrayList;
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        super.dismiss();
        pm.i3(new rm7(this, (byte) 0), 50L);
    }

    @Override // ny0
    public final void m0() {
        int themedColor;
        super.m0();
        try {
            RadialProgressView radialProgressView = this.Q1;
            e eVar = this.E1;
            if (radialProgressView != null && eVar != null) {
                radialProgressView.setProgressColor(eVar.getThemedColor(eve.Bi));
            }
            FrameLayout frameLayout = this.R1;
            if (frameLayout != null && eVar != null && ((themedColor = eVar.getThemedColor(eve.xi)) != this.V1 || this.W1 != eve.I.o())) {
                this.W1 = eve.I.o();
                this.V1 = themedColor;
                eve.G1(frameLayout.getBackground(), themedColor, false);
                eve.G1(frameLayout.getBackground(), wue.b(themedColor), true);
                frameLayout.invalidate();
            }
            ImageView imageView = this.J1;
            if (imageView == null || !(imageView.getDrawable() instanceof qh2)) {
                return;
            }
            ((qh2) imageView.getDrawable()).b(eve.u0(eve.g5, this.K0));
            imageView.invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.y1) {
            this.y1 = false;
            return;
        }
        this.w1 = true;
        this.G1.setText(((ox2) this.t1.get(i)).c);
        this.w1 = false;
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        super.show();
        this.l1.getEditText().requestFocus();
        this.l1.getEditText().setSelection(this.l1.getEditText().length());
        pm.i3(new rm7(this, (byte) 1), 50L);
    }

    @Override // ny0
    public final void x(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.y7));
        hashSet.add(Integer.valueOf(eve.x7));
        hashSet.add(Integer.valueOf(eve.f6));
        hashSet.add(Integer.valueOf(eve.B6));
    }

    public final void z0() {
        this.z1 = true;
        pm.Y3(this.P1, false, 0.5f, true, true);
        pm.Y3(this.Q1, true, 0.5f, true, true);
        String str = "+" + this.G1.getText().toString() + this.I1.getText().toString();
        String obj = this.l1.getEditText().getText().toString();
        String obj2 = this.m1.getEditText().getText().toString();
        vx7 vx7Var = this.q1;
        String obj3 = vx7Var.getVisibility() == 0 ? vx7Var.getEditText().getText().toString() : "";
        n5e n5eVar = new n5e();
        czb czbVar = new czb();
        czbVar.first_name = obj;
        czbVar.last_name = obj2;
        czbVar.phone = str;
        if (!TextUtils.isEmpty(obj3)) {
            h1d h1dVar = new h1d();
            czbVar.note = h1dVar;
            h1dVar.text = obj3;
        }
        n5eVar.contacts.add(czbVar);
        ConnectionsManager.getInstance(this.a).bindRequestToGuid(ConnectionsManager.getInstance(this.a).sendRequest(n5eVar, new y95(this, czbVar, n5eVar, (byte) 26), 2), this.F1);
        if (this.K1.a.q) {
            Context context = getContext();
            ArrayList<ContentProviderOperation> arrayList = new ArrayList<>();
            ContentProviderOperation.Builder newInsert = ContentProviderOperation.newInsert(ContactsContract.RawContacts.CONTENT_URI);
            newInsert.withValue("account_type", null);
            newInsert.withValue("account_name", null);
            arrayList.add(newInsert.build());
            Uri uri = ContactsContract.Data.CONTENT_URI;
            ContentProviderOperation.Builder withValue = ContentProviderOperation.newInsert(uri).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/name");
            if (!TextUtils.isEmpty(obj)) {
                withValue = withValue.withValue("data2", obj);
            }
            if (!TextUtils.isEmpty(obj2)) {
                withValue = withValue.withValue("data2", obj2);
            }
            arrayList.add(withValue.build());
            if (!str.isEmpty()) {
                arrayList.add(ContentProviderOperation.newInsert(uri).withValueBackReference("raw_contact_id", 0).withValue("mimetype", "vnd.android.cursor.item/phone_v2").withValue("data1", str).withValue("data2", 2).build());
            }
            try {
                context.getContentResolver().applyBatch("com.android.contacts", arrayList);
            } catch (OperationApplicationException | RemoteException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
