// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x8 extends e {
    public xi6 H;
    public final int[] I;
    public int J;
    public boolean K;
    public tj9 a;
    public GradientDrawable b;
    public w8 c;
    public TextView d;
    public TextView e;
    public TextView f;
    public LinearLayout h;
    public final TextView[] n;
    public TextView r;
    public int[] s;
    public final byte w;
    public boolean x;
    public j04 y;

    /* JADX WARN: Multi-variable type inference failed */
    public x8(int i) {
        super(null);
        this.n = new TextView[6];
        this.I = new int[2];
        this.w = i;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        float f;
        float f2;
        float f3;
        a aVar = this.actionBar;
        int i = 3;
        final byte b = 1;
        final byte b2 = 0;
        if (aVar != null) {
            qsd.h(ord.X5, null, aVar);
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            qsd.l(this.actionBar, 1, ord.p8, null);
            qsd.l(this.actionBar, 3, ord.n8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new u8(this, b2));
        }
        v8 v8Var = new v8(this, context, b2);
        this.fragmentView = v8Var;
        qsd.h(ord.X5, null, v8Var);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        viewGroup.setOnTouchListener(new s8((byte) 0));
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            viewGroup.addView(aVar2);
        }
        tj9 tj9Var = new tj9(context);
        this.a = tj9Var;
        viewGroup.addView(tj9Var);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = ord.A6;
        qsd.X(textView, i2, null);
        this.e.setGravity(1);
        this.e.setPadding(an.M(32.0f), 0, an.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b3 = this.w;
        if (b3 == 3) {
            i2 = ord.xi;
        }
        qsd.X(textView2, i2, null);
        this.d.setGravity(1);
        float f4 = 15.0f;
        this.d.setTextSize(1, 15.0f);
        this.d.setSingleLine(true);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setPadding(an.M(32.0f), 0, an.M(32.0f), 0);
        this.d.setVisibility(8);
        viewGroup.addView(this.d);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        qsd.X(textView3, ord.x6, null);
        this.f.setGravity(1);
        this.f.setLineSpacing(an.M(2.0f), 1.0f);
        this.f.setTextSize(1, 15.0f);
        if (b3 == 6 || b3 == 3) {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(an.M(48.0f), 0, an.M(48.0f), 0);
        } else {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(an.M(32.0f), 0, an.M(32.0f), 0);
        }
        viewGroup.addView(this.f);
        int i3 = 2;
        int i4 = 5;
        if (b3 == 5) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.h = linearLayout;
            linearLayout.setOrientation(1);
            f3 = 2.0f;
            this.h.setPadding(an.M(f2), 0, an.M(f2), 0);
            this.h.setGravity(qo6.a0 ? 5 : 3);
            viewGroup.addView(this.h);
            int i5 = 0;
            while (i5 < i) {
                LinearLayout j = de9.j(context, 0);
                this.h.addView(j, tzg.k(0.0f, 0.0f, 0.0f, i5 != i3 ? 7.0f : 0.0f, -2, -2));
                int i6 = i5 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i6] = textView4;
                int i7 = ord.A6;
                qsd.X(textView4, i7, null);
                textViewArr[i6].setGravity(qo6.a0 ? i4 : 3);
                textViewArr[i6].setTextSize(1, f4);
                int i8 = i5 + 1;
                textViewArr[i6].setText(String.format(qo6.a0 ? ".%d" : "%d.", Integer.valueOf(i8)));
                textViewArr[i6].setTypeface(an.o());
                int i9 = i6 + 1;
                TextView textView5 = new TextView(context);
                textViewArr[i9] = textView5;
                qsd.X(textView5, i7, null);
                textViewArr[i9].setGravity(qo6.a0 ? 5 : 3);
                textViewArr[i9].setTextSize(1, f4);
                if (i5 == 0) {
                    qsd.G(textViewArr[i9], ord.D6, null);
                    qsd.C(textViewArr[i9], ord.E6, null);
                    String M0 = qo6.M0(2131753846, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i9].setMovementMethod(new wm(b2));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new pce(qo6.M0(2131753847, null), (gqd) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i9].setText(spannableStringBuilder);
                } else if (i5 == 1) {
                    textViewArr[i9].setText(qo6.M0(2131753845, null));
                } else {
                    textViewArr[i9].setText(qo6.M0(2131753844, null));
                }
                if (qo6.a0) {
                    j.setGravity(5);
                    j.addView(textViewArr[i9], tzg.l(1.0f, 0, -2));
                    j.addView(textViewArr[i6], tzg.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    j.addView(textViewArr[i6], tzg.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    j.addView(textViewArr[i9], tzg.o(-2, -2));
                }
                i5 = i8;
                i = 3;
                f4 = 15.0f;
                i3 = 2;
                i4 = 5;
            }
            this.f.setVisibility(8);
        } else {
            f3 = 2.0f;
        }
        TextView textView6 = new TextView(context);
        this.r = textView6;
        qsd.X(textView6, ord.x6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(an.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(an.M(f), 0, an.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.c = w8Var;
        m6h.b(w8Var, 0.02f, 1.2f);
        this.c.setPadding(an.M(34.0f), 0, an.M(34.0f), 0);
        this.c.setGravity(17);
        qsd.X(this.c, ord.Bi, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(an.o());
        w8 w8Var2 = this.c;
        int M = an.M(f2);
        int i10 = ord.zi;
        int v0 = ord.v0(null, i10, false);
        qsd.R(w8Var2, ord.h0(M, M, M, M, 0, v0, v0), null, qsd.M(i10), null);
        viewGroup.addView(this.c);
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: t8
            public final /* synthetic */ x8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                x8 x8Var = this.b;
                switch (b4) {
                    case 0:
                        if (x8Var.getParentActivity() != null) {
                            byte b5 = x8Var.w;
                            if (b5 == 0) {
                                x8Var.presentFragment(new fl1(de9.i(0, "step")), true);
                                break;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                alertDialog$Builder.a.V = qo6.M0(2131746852, null);
                                alertDialog$Builder.a.X = qo6.M0(2131746854, null);
                                alertDialog$Builder.j(qo6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                x8Var.showDialog(alertDialog$Builder.a);
                                break;
                            } else if (b5 == 5) {
                                if (x8Var.getParentActivity() != null) {
                                    if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                        jd1.r0(x8Var.getParentActivity(), 1, new mgf(x8Var, (byte) 3));
                                        break;
                                    } else {
                                        x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                        break;
                                    }
                                }
                            } else if (b5 == 6) {
                                x8Var.presentFragment(new PasscodeActivity(1), true);
                                xi6 xi6Var = x8Var.H;
                                if (xi6Var != null) {
                                    an.h3(xi6Var);
                                    x8Var.H = null;
                                    break;
                                }
                            }
                        }
                        break;
                    case 1:
                        if (!x8Var.a.getAnimatedDrawable().m0) {
                            x8Var.a.getAnimatedDrawable().J(0, false, false);
                            x8Var.a.d();
                            break;
                        }
                        break;
                    case 2:
                        if (!x8Var.a.getAnimatedDrawable().m0) {
                            x8Var.a.getAnimatedDrawable().J(0, false, false);
                            x8Var.a.d();
                            break;
                        }
                        break;
                    default:
                        ((ActionBarLayout) x8Var.getParentLayout()).k(true, false);
                        break;
                }
            }
        });
        if (b3 == 0) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.channel_create, e38.d3, e38.d3, null);
            this.e.setText(qo6.M0(2131752405, null));
            this.f.setText(qo6.M0(2131752406, null));
            this.c.setText(qo6.M0(2131752407, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 3) {
            this.d.setVisibility(0);
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_change_number, e38.d3, e38.d3, null);
            final byte b4 = 2;
            this.a.setOnClickListener(new View.OnClickListener(this) { // from class: t8
                public final /* synthetic */ x8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b4;
                    x8 x8Var = this.b;
                    switch (b42) {
                        case 0:
                            if (x8Var.getParentActivity() != null) {
                                byte b5 = x8Var.w;
                                if (b5 == 0) {
                                    x8Var.presentFragment(new fl1(de9.i(0, "step")), true);
                                    break;
                                } else if (b5 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                    alertDialog$Builder.a.V = qo6.M0(2131746852, null);
                                    alertDialog$Builder.a.X = qo6.M0(2131746854, null);
                                    alertDialog$Builder.j(qo6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    x8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b5 == 5) {
                                    if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            jd1.r0(x8Var.getParentActivity(), 1, new mgf(x8Var, (byte) 3));
                                            break;
                                        } else {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b5 == 6) {
                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                    xi6 xi6Var = x8Var.H;
                                    if (xi6Var != null) {
                                        an.h3(xi6Var);
                                        x8Var.H = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!x8Var.a.getAnimatedDrawable().m0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!x8Var.a.getAnimatedDrawable().m0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) x8Var.getParentLayout()).k(true, false);
                            break;
                    }
                }
            });
            mfe userConfig = getUserConfig();
            TLRPC.User b22 = getMessagesController().b2(Long.valueOf(userConfig.n));
            if (b22 == null) {
                b22 = userConfig.f();
            }
            if (b22 != null) {
                this.d.setText(qo6.a0("PhoneNumberKeepButton", null, 2131746849, ayb.k(new StringBuilder("+"), b22.phone, wn8.g())));
            }
            final byte b5 = 3;
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: t8
                public final /* synthetic */ x8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b5;
                    x8 x8Var = this.b;
                    switch (b42) {
                        case 0:
                            if (x8Var.getParentActivity() != null) {
                                byte b52 = x8Var.w;
                                if (b52 == 0) {
                                    x8Var.presentFragment(new fl1(de9.i(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                    alertDialog$Builder.a.V = qo6.M0(2131746852, null);
                                    alertDialog$Builder.a.X = qo6.M0(2131746854, null);
                                    alertDialog$Builder.j(qo6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    x8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            jd1.r0(x8Var.getParentActivity(), 1, new mgf(x8Var, (byte) 3));
                                            break;
                                        } else {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                    xi6 xi6Var = x8Var.H;
                                    if (xi6Var != null) {
                                        an.h3(xi6Var);
                                        x8Var.H = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!x8Var.a.getAnimatedDrawable().m0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!x8Var.a.getAnimatedDrawable().m0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) x8Var.getParentLayout()).k(true, false);
                            break;
                    }
                }
            });
            this.e.setText(qo6.M0(2131746853, null));
            this.f.setText(an.X2(qo6.M0(2131746850, null)));
            this.c.setText(qo6.M0(2131746853, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 5) {
            int[] iArr = new int[8];
            this.s = iArr;
            this.a.f(R.raw.qr_login, e38.E5, e38.E5, iArr);
            this.a.setScaleType(ImageView.ScaleType.CENTER);
            this.e.setText(qo6.M0(2131753848, null));
            this.c.setText(qo6.M0(2131753839, null));
            this.a.d();
        } else if (b3 == 6) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_passcode, e38.d3, e38.d3, null);
            this.a.setFocusable(false);
            this.a.setOnClickListener(new View.OnClickListener(this) { // from class: t8
                public final /* synthetic */ x8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b;
                    x8 x8Var = this.b;
                    switch (b42) {
                        case 0:
                            if (x8Var.getParentActivity() != null) {
                                byte b52 = x8Var.w;
                                if (b52 == 0) {
                                    x8Var.presentFragment(new fl1(de9.i(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                    alertDialog$Builder.a.V = qo6.M0(2131746852, null);
                                    alertDialog$Builder.a.X = qo6.M0(2131746854, null);
                                    alertDialog$Builder.j(qo6.M0(2131752495, null), new r8(x8Var, (byte) 1));
                                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                                    x8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            jd1.r0(x8Var.getParentActivity(), 1, new mgf(x8Var, (byte) 3));
                                            break;
                                        } else {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                    xi6 xi6Var = x8Var.H;
                                    if (xi6Var != null) {
                                        an.h3(xi6Var);
                                        x8Var.H = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!x8Var.a.getAnimatedDrawable().m0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!x8Var.a.getAnimatedDrawable().m0) {
                                x8Var.a.getAnimatedDrawable().J(0, false, false);
                                x8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) x8Var.getParentLayout()).k(true, false);
                            break;
                    }
                }
            });
            this.e.setText(qo6.M0(2131747222, null));
            this.f.setText(qo6.M0(2131752485, null));
            this.c.setText(qo6.M0(2131751078, null));
            this.a.d();
            this.x = true;
        }
        if (this.x) {
            this.c.setPadding(an.M(34.0f), an.M(8.0f), an.M(34.0f), an.M(8.0f));
            this.c.setTextSize(1, 15.0f);
        }
        m0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = ord.A6;
        arrayList.add(new ssd(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.D6));
        arrayList.add(new ssd(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return gr2.h(ord.v0(null, ord.X5, true)) > 0.699999988079071d;
    }

    public final void m0() {
        int i = ord.xi;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(ord.yi);
        boolean z = this.K;
        int[] iArr = this.I;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.K = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(ord.v0(null, ord.Bi, false));
        int v0 = ord.v0(null, ord.zi, false);
        if (this.c.getBackground() == null) {
            w8 w8Var = this.c;
            int M = an.M(24.0f);
            w8Var.setBackground(ord.h0(M, M, M, M, 0, v0, v0));
        } else if (v0 != this.J) {
            ord.G1(this.c.getBackground(), v0, true);
        }
        this.J = v0;
        int[] iArr2 = this.s;
        if (iArr2 == null || this.a == null) {
            return;
        }
        iArr2[0] = 3355443;
        iArr2[1] = ord.v0(null, ord.A6, false);
        int[] iArr3 = this.s;
        iArr3[2] = 16777215;
        int i2 = ord.X5;
        iArr3[3] = ord.v0(null, i2, false);
        int[] iArr4 = this.s;
        iArr4[4] = 5285866;
        iArr4[5] = ord.v0(null, i, false);
        int[] iArr5 = this.s;
        iArr5[6] = 2170912;
        iArr5[7] = ord.v0(null, i2, false);
        tj9 tj9Var = this.a;
        int[] iArr6 = this.s;
        qj9 qj9Var = tj9Var.b;
        if (qj9Var != null) {
            qj9Var.n = iArr6;
            qj9Var.C();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            jd1.r0(getParentActivity(), 1, new mgf((Object) this, (byte) 3));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = an.X2(qo6.M0(2131746067, null));
        alertDialog$Builder.j(qo6.M0(2131746865, null), new r8(this, b));
        alertDialog$Builder.g(qo6.M0(2131751695, null), null);
        int i2 = ord.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, ord.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        m0();
    }
}
