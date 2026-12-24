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
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_importContacts;
import org.telegram.tlgen.TLMethod_contacts_resolvePhone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vz7 extends i01 implements AdapterView.OnItemSelectedListener {
    public String A1;
    public boolean B1;
    public String C1;
    public String D1;
    public final e E1;
    public final int F1;
    public final uz7 G1;
    public final View H1;
    public final uz7 I1;
    public final ImageView J1;
    public final fl2 K1;
    public final TextView L1;
    public final LinearLayout M1;
    public int N1;
    public final a01 O1;
    public final TextView P1;
    public final RadialProgressView Q1;
    public final FrameLayout R1;
    public final TextView S1;
    public String T1;
    public int U1;
    public int V1;
    public boolean W1;
    public final LinearLayout k1;
    public final za8 l1;
    public final za8 m1;
    public final FrameLayout n1;
    public final View o1;
    public final f81 p1;
    public final za8 q1;
    public final ab8 r1;
    public final vj6 s1;
    public final ArrayList t1;
    public final HashMap u1;
    public final HashMap v1;
    public boolean w1;
    public boolean x1;
    public boolean y1;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x069e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x06b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vz7(e eVar, Context context) {
        super(context, true);
        String str;
        String str2;
        int i;
        e33 e33Var;
        TelephonyManager telephonyManager;
        final byte b = 1;
        this.t1 = new ArrayList();
        this.u1 = new HashMap();
        this.v1 = new HashMap();
        this.U1 = -1;
        E();
        this.y = true;
        this.R0 = true;
        this.F1 = ConnectionsManager.generateClassGuid();
        this.E1 = eVar;
        Context context2 = getContext();
        int i2 = 4;
        final char c = 4;
        new u13(context2, 1).setVisibility(4);
        ScrollView scrollView = new ScrollView(context2);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.k1 = linearLayout;
        final byte b2 = 0;
        linearLayout.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        this.k1.setOrientation(1);
        scrollView.addView(this.k1, mgf.x(-1, -2, 51));
        this.k1.setOnTouchListener(new x72((byte) 10));
        FrameLayout frameLayout = new FrameLayout(context2);
        this.k1.addView(frameLayout, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        za8 za8Var = new za8(context2);
        this.l1 = za8Var;
        za8Var.getEditText().setInputType(49152);
        byte b3 = 5;
        this.l1.getEditText().setImeOptions(5);
        this.l1.setHint(xo6.M0(2131750612, null));
        if (this.C1 != null) {
            this.l1.getEditText().setText(this.C1);
            this.C1 = null;
        }
        frameLayout.addView(this.l1, mgf.d(-1, 58.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        this.l1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: rz7
            public final /* synthetic */ vz7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b4 = b;
                vz7 vz7Var = this.b;
                switch (b4) {
                    case 0:
                        if (i3 == 5) {
                            vz7Var.G1.requestFocus();
                            uz7 uz7Var = vz7Var.G1;
                            uz7Var.setSelection(uz7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            vz7Var.m1.requestFocus();
                            vz7Var.m1.getEditText().setSelection(vz7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            vz7Var.G1.requestFocus();
                            uz7 uz7Var2 = vz7Var.G1;
                            uz7Var2.setSelection(uz7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            vz7Var.I1.requestFocus();
                            uz7 uz7Var3 = vz7Var.I1;
                            uz7Var3.setSelection(uz7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            vz7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        za8 za8Var2 = new za8(context2);
        this.m1 = za8Var2;
        za8Var2.setBackground(null);
        this.m1.getEditText().setInputType(49152);
        this.m1.getEditText().setImeOptions(5);
        this.m1.setHint(xo6.M0(2131748668, null));
        if (this.D1 != null) {
            this.m1.getEditText().setText(this.D1);
            this.D1 = null;
        }
        frameLayout.addView(this.m1, mgf.d(-1, 58.0f, 51, 0.0f, 68.0f, 0.0f, 0.0f));
        final byte b4 = 2;
        this.m1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: rz7
            public final /* synthetic */ vz7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                byte b42 = b4;
                vz7 vz7Var = this.b;
                switch (b42) {
                    case 0:
                        if (i3 == 5) {
                            vz7Var.G1.requestFocus();
                            uz7 uz7Var = vz7Var.G1;
                            uz7Var.setSelection(uz7Var.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i3 == 5) {
                            vz7Var.m1.requestFocus();
                            vz7Var.m1.getEditText().setSelection(vz7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i3 == 5) {
                            vz7Var.G1.requestFocus();
                            uz7 uz7Var2 = vz7Var.G1;
                            uz7Var2.setSelection(uz7Var2.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i3 == 5) {
                            vz7Var.I1.requestFocus();
                            uz7 uz7Var3 = vz7Var.I1;
                            uz7Var3.setSelection(uz7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i3 == 5) {
                            vz7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        ab8 ab8Var = new ab8(context2, null);
        this.r1 = ab8Var;
        ab8Var.addView(linearLayout2, mgf.d(-1, -2.0f, 16, 4.0f, 8.0f, 16.0f, 8.0f));
        this.r1.setText(xo6.M0(2131746852, null));
        this.k1.addView(this.r1, mgf.k(0.0f, 12.0f, 0.0f, 6.0f, -1, 58));
        vj6 vj6Var = new vj6(context2, null);
        this.s1 = vj6Var;
        vj6Var.setTextSize(1, 12.0f);
        n9c.X(this.s1, l8c.s6, this.K0);
        n9c.G(this.s1, l8c.Rc, this.K0);
        this.k1.addView(this.s1, mgf.k(12.0f, 0.0f, 12.0f, 0.0f, -1, -2));
        FrameLayout frameLayout2 = new FrameLayout(context2);
        a01 a01Var = new a01(context2, (byte) 5);
        this.O1 = a01Var;
        a01Var.setTextSize(1, 16.0f);
        this.O1.setFocusable(false);
        this.O1.setGravity(17);
        final byte b5 = 2;
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: qz7
            public final /* synthetic */ vz7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b6 = b5;
                vz7 vz7Var = this.b;
                switch (b6) {
                    case 0:
                        vz7Var.dismiss();
                        pd1.q0(LaunchActivity.O1, 1, new oo4(vz7Var, (byte) 21));
                        break;
                    case 1:
                        e eVar2 = vz7Var.E1;
                        if (!vz7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (vz7Var.l1.getEditText().length() != 0) {
                                if (vz7Var.G1.length() != 0) {
                                    if (vz7Var.I1.length() != 0) {
                                        if (!vz7Var.K1.a.q) {
                                            vz7Var.z0();
                                            break;
                                        } else {
                                            hkf.c(R.raw.permission_request_contacts, 2131746869, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new sj7(vz7Var, (byte) 4));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        cn.D3(vz7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    cn.D3(vz7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                cn.D3(vz7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        i33 i33Var = new i33(null, true);
                        i33Var.r = new lo4(vz7Var, (byte) 22);
                        vz7Var.E1.showAsSheet(i33Var);
                        break;
                    default:
                        vz7Var.K1.a(!r5.a.q, true);
                        vz7Var.F0(true);
                        break;
                }
            }
        });
        int M = cn.M(6.0f);
        int i3 = l8c.c6;
        int v0 = l8c.v0(null, i3, false);
        l4a h0 = l8c.h0(M, M, M, M, 0, v0, v0);
        j9c M2 = n9c.M(i3);
        frameLayout2.setBackground(h0);
        n9c.j(frameLayout2, h0, null, M2, null);
        frameLayout2.addView(this.O1, mgf.e(-1, -2, 16));
        linearLayout2.addView(frameLayout2, mgf.o(42, -1));
        TextView textView = new TextView(context2);
        this.S1 = textView;
        textView.setText("+");
        this.S1.setTextSize(1, 16.0f);
        this.S1.setFocusable(false);
        linearLayout2.addView(this.S1, mgf.o(-2, -2));
        uz7 uz7Var = new uz7(this, context2, b2);
        this.G1 = uz7Var;
        int i4 = l8c.A6;
        n9c.X(uz7Var, i4, null);
        this.G1.setInputType(3);
        this.G1.setCursorSize(cn.M(20.0f));
        this.G1.setCursorWidth(1.5f);
        this.G1.setPadding(cn.M(10.0f), 0, 0, 0);
        this.G1.setTextSize(1, 16.0f);
        this.G1.setMaxLines(1);
        this.G1.setGravity(19);
        this.G1.setImeOptions(268435461);
        this.G1.setBackground(null);
        this.G1.setContentDescription(xo6.M0(2131748376, null));
        linearLayout2.addView(this.G1, mgf.k(-9.0f, 0.0f, 0.0f, 0.0f, 55, 36));
        this.G1.addTextChangedListener(new os6(this, b3));
        final byte b6 = 3;
        this.G1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: rz7
            public final /* synthetic */ vz7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b42 = b6;
                vz7 vz7Var = this.b;
                switch (b42) {
                    case 0:
                        if (i32 == 5) {
                            vz7Var.G1.requestFocus();
                            uz7 uz7Var2 = vz7Var.G1;
                            uz7Var2.setSelection(uz7Var2.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            vz7Var.m1.requestFocus();
                            vz7Var.m1.getEditText().setSelection(vz7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            vz7Var.G1.requestFocus();
                            uz7 uz7Var22 = vz7Var.G1;
                            uz7Var22.setSelection(uz7Var22.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            vz7Var.I1.requestFocus();
                            uz7 uz7Var3 = vz7Var.I1;
                            uz7Var3.setSelection(uz7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            vz7Var.R1.callOnClick();
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        this.H1 = new View(context2);
        LinearLayout.LayoutParams k = mgf.k(4.0f, 8.0f, 12.0f, 8.0f, 0, -1);
        k.width = Math.max(2, cn.M(0.5f));
        linearLayout2.addView(this.H1, k);
        uz7 uz7Var2 = new uz7(this, context2, b);
        this.I1 = uz7Var2;
        n9c.X(uz7Var2, i4, null);
        this.I1.setInputType(3);
        this.I1.setPadding(0, 0, 0, 0);
        this.I1.setCursorSize(cn.M(20.0f));
        this.I1.setCursorWidth(1.5f);
        this.I1.setTextSize(1, 16.0f);
        this.I1.setMaxLines(1);
        this.I1.setGravity(19);
        this.I1.setImeOptions(268435461);
        this.I1.setBackground(null);
        this.I1.setContentDescription(xo6.M0(2131746852, null));
        linearLayout2.addView(this.I1, mgf.o(-1, 36));
        this.I1.addTextChangedListener(new qo2(this, (byte) 2));
        this.I1.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: rz7
            public final /* synthetic */ vz7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i32, KeyEvent keyEvent) {
                byte b42 = c;
                vz7 vz7Var = this.b;
                switch (b42) {
                    case 0:
                        if (i32 == 5) {
                            vz7Var.G1.requestFocus();
                            uz7 uz7Var22 = vz7Var.G1;
                            uz7Var22.setSelection(uz7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            vz7Var.m1.requestFocus();
                            vz7Var.m1.getEditText().setSelection(vz7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            vz7Var.G1.requestFocus();
                            uz7 uz7Var222 = vz7Var.G1;
                            uz7Var222.setSelection(uz7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            vz7Var.I1.requestFocus();
                            uz7 uz7Var3 = vz7Var.I1;
                            uz7Var3.setSelection(uz7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            vz7Var.R1.callOnClick();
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
        this.r1.addView(this.J1, mgf.d(24, 24.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        fl2 fl2Var = new fl2(21, this.K0, context2);
        this.K1 = fl2Var;
        fl2Var.b(l8c.b7, l8c.d7, l8c.e7);
        this.K1.setDrawUnchecked(true);
        this.K1.a(false, false);
        this.K1.setDrawBackgroundAsArc(10);
        TextView textView2 = new TextView(context2);
        this.L1 = textView2;
        n9c.X(textView2, i4, this.K0);
        this.L1.setTextSize(1, 14.0f);
        this.L1.setText(xo6.M0(2131754438, null));
        LinearLayout linearLayout3 = new LinearLayout(context2);
        this.M1 = linearLayout3;
        linearLayout3.setOrientation(0);
        this.M1.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
        this.M1.addView(this.K1, mgf.t(21, 21, 16, 0, 0, 9, 0));
        this.M1.addView(this.L1, mgf.r(-2, -2, 16));
        final byte b7 = 3;
        this.M1.setOnClickListener(new View.OnClickListener(this) { // from class: qz7
            public final /* synthetic */ vz7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b62 = b7;
                vz7 vz7Var = this.b;
                switch (b62) {
                    case 0:
                        vz7Var.dismiss();
                        pd1.q0(LaunchActivity.O1, 1, new oo4(vz7Var, (byte) 21));
                        break;
                    case 1:
                        e eVar2 = vz7Var.E1;
                        if (!vz7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (vz7Var.l1.getEditText().length() != 0) {
                                if (vz7Var.G1.length() != 0) {
                                    if (vz7Var.I1.length() != 0) {
                                        if (!vz7Var.K1.a.q) {
                                            vz7Var.z0();
                                            break;
                                        } else {
                                            hkf.c(R.raw.permission_request_contacts, 2131746869, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new sj7(vz7Var, (byte) 4));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        cn.D3(vz7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    cn.D3(vz7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                cn.D3(vz7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        i33 i33Var = new i33(null, true);
                        i33Var.r = new lo4(vz7Var, (byte) 22);
                        vz7Var.E1.showAsSheet(i33Var);
                        break;
                    default:
                        vz7Var.K1.a(!r5.a.q, true);
                        vz7Var.F0(true);
                        break;
                }
            }
        });
        this.M1.setTranslationY(cn.M(-21.33f));
        this.M1.setPivotX(0.0f);
        anf.b(this.M1, 0.0125f, 1.2f);
        n9c.R(this.M1, l8c.W(l8c.u0(i3, this.K0), 6, 6), null, n9c.M(i3), this.K0);
        this.k1.addView(this.M1, mgf.k(0.0f, 5.0f, 0.0f, 0.0f, -2, -2));
        FrameLayout frameLayout3 = new FrameLayout(context2);
        this.n1 = frameLayout3;
        frameLayout3.setTranslationY(cn.M(-10.665f));
        this.k1.addView(this.n1, mgf.k(0.0f, 6.0f, 0.0f, -6.0f, -1, -2));
        View view = new View(context2);
        this.o1 = view;
        n9c.h(l8c.X6, this.K0, view);
        this.n1.addView(this.o1, mgf.d(-1, 1.0f / cn.p, 48, 0.0f, 6.0f, 0.0f, 0.0f));
        f81 f81Var = new f81(this.K0, context2, false);
        this.p1 = f81Var;
        f81Var.f();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("QR");
        spannableStringBuilder.setSpan(new pr2(R.drawable.header_qr_24, 0), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.append((CharSequence) xo6.M0(2131754441, null));
        this.p1.i(spannableStringBuilder, false, true);
        this.p1.setOnClickListener(new View.OnClickListener(this) { // from class: qz7
            public final /* synthetic */ vz7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b62 = b2;
                vz7 vz7Var = this.b;
                switch (b62) {
                    case 0:
                        vz7Var.dismiss();
                        pd1.q0(LaunchActivity.O1, 1, new oo4(vz7Var, (byte) 21));
                        break;
                    case 1:
                        e eVar2 = vz7Var.E1;
                        if (!vz7Var.z1 && eVar2 != null && eVar2.getParentActivity() != null) {
                            if (vz7Var.l1.getEditText().length() != 0) {
                                if (vz7Var.G1.length() != 0) {
                                    if (vz7Var.I1.length() != 0) {
                                        if (!vz7Var.K1.a.q) {
                                            vz7Var.z0();
                                            break;
                                        } else {
                                            hkf.c(R.raw.permission_request_contacts, 2131746869, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new sj7(vz7Var, (byte) 4));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        cn.D3(vz7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    cn.D3(vz7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar2.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                cn.D3(vz7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        i33 i33Var = new i33(null, true);
                        i33Var.r = new lo4(vz7Var, (byte) 22);
                        vz7Var.E1.showAsSheet(i33Var);
                        break;
                    default:
                        vz7Var.K1.a(!r5.a.q, true);
                        vz7Var.F0(true);
                        break;
                }
            }
        });
        this.n1.addView(this.p1, mgf.d(-1, 48.0f, 48, 0.0f, 12.0f, 0.0f, 0.0f));
        za8 za8Var3 = new za8(context2);
        this.q1 = za8Var3;
        za8Var3.setBackground(null);
        this.q1.getEditText().setInputType(49152);
        this.q1.getEditText().setImeOptions(5);
        this.q1.setHint(xo6.M0(2131746211, null));
        this.n1.addView(this.q1, mgf.d(-1, 58.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        this.q1.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: rz7
            public final /* synthetic */ vz7 b;

            {
                this.b = this;
            }

            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView22, int i32, KeyEvent keyEvent) {
                byte b42 = b2;
                vz7 vz7Var = this.b;
                switch (b42) {
                    case 0:
                        if (i32 == 5) {
                            vz7Var.G1.requestFocus();
                            uz7 uz7Var22 = vz7Var.G1;
                            uz7Var22.setSelection(uz7Var22.length());
                            break;
                        }
                        break;
                    case 1:
                        if (i32 == 5) {
                            vz7Var.m1.requestFocus();
                            vz7Var.m1.getEditText().setSelection(vz7Var.m1.getEditText().length());
                            break;
                        }
                        break;
                    case 2:
                        if (i32 == 5) {
                            vz7Var.G1.requestFocus();
                            uz7 uz7Var222 = vz7Var.G1;
                            uz7Var222.setSelection(uz7Var222.length());
                            break;
                        }
                        break;
                    case 3:
                        if (i32 == 5) {
                            vz7Var.I1.requestFocus();
                            uz7 uz7Var3 = vz7Var.I1;
                            uz7Var3.setSelection(uz7Var3.length());
                            break;
                        }
                        break;
                    default:
                        if (i32 == 5) {
                            vz7Var.R1.callOnClick();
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
                e33 e33Var2 = new e33();
                e33Var2.a = split[2];
                e33Var2.c = split[0];
                e33Var2.d = split[1];
                this.t1.add(0, e33Var2);
                List list = (List) this.u1.get(split[0]);
                if (list == null) {
                    HashMap hashMap2 = this.u1;
                    String str3 = split[0];
                    ArrayList arrayList = new ArrayList();
                    hashMap2.put(str3, arrayList);
                    list = arrayList;
                }
                list.add(e33Var2);
                if (split.length > 3) {
                    this.v1.put(split[0], Collections.singletonList(split[3]));
                }
                hashMap.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        Collections.sort(this.t1, Comparator$-CC.comparing(new m20((byte) 15)));
        if (TextUtils.isEmpty(this.A1)) {
            try {
                telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
            } catch (Exception e2) {
                tk4.g(e2, true);
            }
            if (telephonyManager != null) {
                str = telephonyManager.getSimCountryIso().toUpperCase();
                if (str != null && (str2 = (String) hashMap.get(str)) != null) {
                    i = 0;
                    while (true) {
                        if (i < this.t1.size()) {
                            e33Var = null;
                            break;
                        } else {
                            if (Objects.equals(((e33) this.t1.get(i)).a, str2)) {
                                e33Var = (e33) this.t1.get(i);
                                break;
                            }
                            i++;
                        }
                    }
                    if (e33Var != null) {
                        this.G1.setText(e33Var.c);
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
                if (e33Var != null) {
                }
            }
            if (this.G1.length() == 0) {
            }
        } else {
            TLRPC.User f = this.E1.getUserConfig().f();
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
        this.P1.setText(xo6.M0(2131751674, null));
        TextView textView4 = this.P1;
        e eVar2 = this.E1;
        int i5 = l8c.Bi;
        textView4.setTextColor(eVar2.getThemedColor(i5));
        this.P1.setTextSize(1, 15.0f);
        this.P1.setTypeface(cn.o());
        anf.b(this.R1, 0.02f, 1.2f);
        RadialProgressView radialProgressView = new RadialProgressView(context2, null);
        this.Q1 = radialProgressView;
        radialProgressView.setSize(cn.M(20.0f));
        this.Q1.setProgressColor(this.E1.getThemedColor(i5));
        this.R1.addView(this.P1, mgf.c(-1.0f, -1));
        this.R1.addView(this.Q1, mgf.e(40, 40, 17));
        this.k1.addView(this.R1, mgf.t(-1, 48, 0, 0, 8, 0, 4));
        cn.X3(this.P1, true, 1.0f, true, false);
        cn.X3(this.Q1, false, 1.0f, true, false);
        this.R1.setBackground(d8c.e(this.E1.getThemedColor(l8c.xi), 24.0f));
        this.R1.setOnClickListener(new View.OnClickListener(this) { // from class: qz7
            public final /* synthetic */ vz7 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b62 = b;
                vz7 vz7Var = this.b;
                switch (b62) {
                    case 0:
                        vz7Var.dismiss();
                        pd1.q0(LaunchActivity.O1, 1, new oo4(vz7Var, (byte) 21));
                        break;
                    case 1:
                        e eVar22 = vz7Var.E1;
                        if (!vz7Var.z1 && eVar22 != null && eVar22.getParentActivity() != null) {
                            if (vz7Var.l1.getEditText().length() != 0) {
                                if (vz7Var.G1.length() != 0) {
                                    if (vz7Var.I1.length() != 0) {
                                        if (!vz7Var.K1.a.q) {
                                            vz7Var.z0();
                                            break;
                                        } else {
                                            hkf.c(R.raw.permission_request_contacts, 2131746869, new String[]{"android.permission.WRITE_CONTACTS"}, new String[]{"android.permission.WRITE_CONTACTS"}, new sj7(vz7Var, (byte) 4));
                                            break;
                                        }
                                    } else {
                                        Vibrator vibrator = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                        if (vibrator != null) {
                                            vibrator.vibrate(200L);
                                        }
                                        cn.D3(vz7Var.I1);
                                        break;
                                    }
                                } else {
                                    Vibrator vibrator2 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                    if (vibrator2 != null) {
                                        vibrator2.vibrate(200L);
                                    }
                                    cn.D3(vz7Var.G1);
                                    break;
                                }
                            } else {
                                Vibrator vibrator3 = (Vibrator) eVar22.getParentActivity().getSystemService("vibrator");
                                if (vibrator3 != null) {
                                    vibrator3.vibrate(200L);
                                }
                                cn.D3(vz7Var.l1);
                                break;
                            }
                        }
                        break;
                    case 2:
                        i33 i33Var = new i33(null, true);
                        i33Var.r = new lo4(vz7Var, (byte) 22);
                        vz7Var.E1.showAsSheet(i33Var);
                        break;
                    default:
                        vz7Var.K1.a(!r5.a.q, true);
                        vz7Var.F0(true);
                        break;
                }
            }
        });
        n9c.X(this.S1, l8c.A6, null);
        n9c.h(l8c.e6, null, this.H1);
        this.Q = scrollView;
        this.R = xo6.M0(2131747907, null);
        this.S = true;
    }

    public static String A0(LaunchActivity launchActivity, TLRPC.User user, String str) {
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
            tk4.g(e, true);
        }
        if (!str.startsWith("+")) {
            if (user == null || TextUtils.isEmpty(user.phone)) {
                return "+".concat(str);
            }
            String str2 = user.phone;
            for (int i = 4; i >= 1; i--) {
                String substring = str2.substring(0, i);
                if (((String) hashMap.get(substring)) != null) {
                    return yz6.m("+", substring, str);
                }
            }
        }
        return str;
    }

    public final void B0(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        a01 a01Var = this.O1;
        if (isEmpty) {
            ViewPropertyAnimator animate = a01Var.animate();
            m93 m93Var = m93.f;
            animate.setInterpolator(m93Var).translationY(cn.M(30.0f)).setDuration(150L);
            this.S1.animate().setInterpolator(m93Var).translationX(-cn.M(30.0f)).setDuration(150L);
            this.G1.animate().setInterpolator(m93Var).translationX(-cn.M(30.0f)).setDuration(150L);
            return;
        }
        a01Var.animate().setInterpolator(cn.H).translationY(0.0f).setDuration(350L).start();
        ViewPropertyAnimator animate2 = this.S1.animate();
        m93 m93Var2 = m93.f;
        animate2.setInterpolator(m93Var2).translationX(0.0f).setDuration(150L);
        this.G1.animate().setInterpolator(m93Var2).translationX(0.0f).setDuration(150L);
        this.O1.setText(charSequence);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a6, code lost:
    
        if (r8 != (-1)) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C0(String str, e33 e33Var) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String E0 = xo6.E0(e33Var.d);
        if (E0 != null) {
            spannableStringBuilder.append((CharSequence) E0);
        }
        int i2 = 0;
        B0(u24.m(spannableStringBuilder, this.O1.getPaint().getFontMetricsInt(), false, null, 0));
        this.N1 = -1;
        uz7 uz7Var = this.I1;
        String replace = uz7Var.getText() != null ? uz7Var.getText().toString().replace(" ", "") : "";
        HashMap hashMap = this.v1;
        if (hashMap.get(str) == null || ((List) hashMap.get(str)).isEmpty()) {
            if (this.N1 != -1) {
                int selectionStart = uz7Var.getSelectionStart();
                int selectionEnd = uz7Var.getSelectionEnd();
                uz7Var.setHintText((String) null);
                uz7Var.setSelection(selectionStart, selectionEnd);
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
            int selectionStart2 = uz7Var.getSelectionStart();
            int selectionEnd2 = uz7Var.getSelectionEnd();
            uz7Var.setHintText(str3 != null ? str3.replace('X', '0') : null);
            uz7Var.setSelection(selectionStart2, selectionEnd2);
            this.N1 = i2;
        }
    }

    public final void D0(String str, boolean z) {
        this.A1 = str;
        this.B1 = z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TLRPC.User f = hwc.h(this.a).f();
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
                        String str3 = ((e33) list.get(0)).c;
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
        ViewPropertyAnimator translationY = this.M1.animate().translationY(z ? -cn.M(21.33f) : 0.0f);
        m93 m93Var = m93.h;
        j19.u(translationY, m93Var, 420L);
        this.n1.animate().translationY(z ? -cn.M(10.665f) : 0.0f).setInterpolator(m93Var).setDuration(420L).start();
    }

    public final void F0(boolean z) {
        boolean z2 = this.K1.a.q;
        final boolean z3 = !z2;
        f81 f81Var = this.p1;
        if (!z) {
            f81Var.animate().cancel();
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
        f81Var.setVisibility(0);
        ViewPropertyAnimator alpha = this.p1.animate().alpha(!z2 ? 1.0f : 0.0f);
        m93 m93Var = m93.h;
        final byte b = 0;
        alpha.setInterpolator(m93Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: sz7
            public final /* synthetic */ vz7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                boolean z4 = z3;
                vz7 vz7Var = this.b;
                switch (b2) {
                    case 0:
                        if (!z4) {
                            vz7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            vz7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            vz7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.o1.setVisibility(0);
        final byte b2 = 1;
        this.o1.animate().alpha(!z2 ? 1.0f : 0.0f).setInterpolator(m93Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: sz7
            public final /* synthetic */ vz7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                boolean z4 = z3;
                vz7 vz7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            vz7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            vz7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            vz7Var.q1.setVisibility(4);
                            break;
                        }
                        break;
                }
            }
        }).start();
        this.q1.setVisibility(0);
        final byte b3 = 2;
        this.q1.animate().alpha(z2 ? 1.0f : 0.0f).setInterpolator(m93Var).setDuration(420L).withEndAction(new Runnable(this) { // from class: sz7
            public final /* synthetic */ vz7 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                boolean z4 = z3;
                vz7 vz7Var = this.b;
                switch (b22) {
                    case 0:
                        if (!z4) {
                            vz7Var.p1.setVisibility(4);
                            break;
                        }
                        break;
                    case 1:
                        if (!z4) {
                            vz7Var.o1.setVisibility(4);
                            break;
                        }
                        break;
                    default:
                        if (z4) {
                            vz7Var.q1.setVisibility(4);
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
        vj6 vj6Var = this.s1;
        ImageView imageView = this.J1;
        if (isEmpty) {
            j19.u(imageView.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f), m93.h, 420L);
            vj6Var.setText("");
            E0(true);
            return;
        }
        j19.u(imageView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f), m93.h, 420L);
        imageView.setImageDrawable(new tm2(cn.M(30.0f), cn.M(3.0f), l8c.u0(l8c.g5, this.K0)));
        vj6Var.setText("");
        E0(true);
        je5 je5Var = new je5((Object) this, (Object) str, (byte) 15);
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) j03.r(this.a).o0.get(ao8.i(str, false));
        if (tL_contact == null) {
            TLMethod_contacts_resolvePhone tLMethod_contacts_resolvePhone = new TLMethod_contacts_resolvePhone();
            tLMethod_contacts_resolvePhone.phone = ao8.i(str, false);
            this.U1 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_contacts_resolvePhone, new al7(this, je5Var, (byte) 2));
        } else {
            TLRPC.User a2 = pq7.v1(this.a).a2(Long.valueOf(tL_contact.user_id));
            if (a2 != null) {
                je5Var.a(a2);
            } else {
                et7.a0(this.a).a.b(new vn7(this, tL_contact, je5Var, (byte) 14));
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

    @Override // i01
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        int i = l8c.A6;
        arrayList.add(new p9c(this.l1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.m1, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        int i2 = l8c.e6;
        arrayList.add(new p9c(this.G1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        int i3 = l8c.f6;
        arrayList.add(new p9c(this.G1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.I1, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.B6));
        arrayList.add(new p9c(this.I1, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.I1, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        return arrayList;
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        cn.h3(new pz7(this, (byte) 0), 50L);
    }

    @Override // i01
    public final void l0() {
        int themedColor;
        super.l0();
        try {
            RadialProgressView radialProgressView = this.Q1;
            e eVar = this.E1;
            if (radialProgressView != null && eVar != null) {
                radialProgressView.setProgressColor(eVar.getThemedColor(l8c.Bi));
            }
            FrameLayout frameLayout = this.R1;
            if (frameLayout != null && eVar != null && ((themedColor = eVar.getThemedColor(l8c.xi)) != this.V1 || this.W1 != l8c.I.o())) {
                this.W1 = l8c.I.o();
                this.V1 = themedColor;
                l8c.G1(frameLayout.getBackground(), themedColor, false);
                l8c.G1(frameLayout.getBackground(), d8c.b(themedColor), true);
                frameLayout.invalidate();
            }
            ImageView imageView = this.J1;
            if (imageView == null || !(imageView.getDrawable() instanceof tm2)) {
                return;
            }
            ((tm2) imageView.getDrawable()).b(l8c.u0(l8c.g5, this.K0));
            imageView.invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (this.y1) {
            this.y1 = false;
            return;
        }
        this.w1 = true;
        this.G1.setText(((e33) this.t1.get(i)).c);
        this.w1 = false;
    }

    @Override // i01, android.app.Dialog
    public final void show() {
        super.show();
        this.l1.getEditText().requestFocus();
        this.l1.getEditText().setSelection(this.l1.getEditText().length());
        cn.h3(new pz7(this, (byte) 1), 50L);
    }

    @Override // i01
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.y7));
        hashSet.add(Integer.valueOf(l8c.x7));
        hashSet.add(Integer.valueOf(l8c.f6));
        hashSet.add(Integer.valueOf(l8c.B6));
    }

    public final void z0() {
        this.z1 = true;
        cn.X3(this.P1, false, 0.5f, true, true);
        cn.X3(this.Q1, true, 0.5f, true, true);
        String str = "+" + this.G1.getText().toString() + this.I1.getText().toString();
        String obj = this.l1.getEditText().getText().toString();
        String obj2 = this.m1.getEditText().getText().toString();
        za8 za8Var = this.q1;
        String obj3 = za8Var.getVisibility() == 0 ? za8Var.getEditText().getText().toString() : "";
        TLMethod_contacts_importContacts tLMethod_contacts_importContacts = new TLMethod_contacts_importContacts();
        TLRPC.TL_inputPhoneContact tL_inputPhoneContact = new TLRPC.TL_inputPhoneContact();
        tL_inputPhoneContact.first_name = obj;
        tL_inputPhoneContact.last_name = obj2;
        tL_inputPhoneContact.phone = str;
        if (!TextUtils.isEmpty(obj3)) {
            tL_inputPhoneContact.flags |= 1;
            TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
            tL_inputPhoneContact.note = tL_textWithEntities;
            tL_textWithEntities.text = obj3;
        }
        tLMethod_contacts_importContacts.contacts.add(tL_inputPhoneContact);
        ConnectionsManager.getInstance(this.a).bindRequestToGuid(ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_contacts_importContacts, new zi5(this, tL_inputPhoneContact, tLMethod_contacts_importContacts, (byte) 26), 2), this.F1);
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
