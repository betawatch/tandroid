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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x8 extends e {
    public uh6 H;
    public final int[] I;
    public int J;
    public boolean K;
    public ei9 a;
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
    public p34 y;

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
            m7c.h(j6c.X5, null, aVar);
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            m7c.l(this.actionBar, 1, j6c.p8, null);
            m7c.l(this.actionBar, 3, j6c.n8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new u8(this, b2));
        }
        v8 v8Var = new v8(this, context, b2);
        this.fragmentView = v8Var;
        m7c.h(j6c.X5, null, v8Var);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        viewGroup.setOnTouchListener(new s8((byte) 0));
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            viewGroup.addView(aVar2);
        }
        ei9 ei9Var = new ei9(context);
        this.a = ei9Var;
        viewGroup.addView(ei9Var);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = j6c.A6;
        m7c.X(textView, i2, null);
        this.e.setGravity(1);
        this.e.setPadding(cm.M(32.0f), 0, cm.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b3 = this.w;
        if (b3 == 3) {
            i2 = j6c.xi;
        }
        m7c.X(textView2, i2, null);
        this.d.setGravity(1);
        float f4 = 15.0f;
        this.d.setTextSize(1, 15.0f);
        this.d.setSingleLine(true);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setPadding(cm.M(32.0f), 0, cm.M(32.0f), 0);
        this.d.setVisibility(8);
        viewGroup.addView(this.d);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        m7c.X(textView3, j6c.x6, null);
        this.f.setGravity(1);
        this.f.setLineSpacing(cm.M(2.0f), 1.0f);
        this.f.setTextSize(1, 15.0f);
        if (b3 == 6 || b3 == 3) {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(cm.M(48.0f), 0, cm.M(48.0f), 0);
        } else {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(cm.M(32.0f), 0, cm.M(32.0f), 0);
        }
        viewGroup.addView(this.f);
        int i3 = 2;
        int i4 = 5;
        if (b3 == 5) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.h = linearLayout;
            linearLayout.setOrientation(1);
            f3 = 2.0f;
            this.h.setPadding(cm.M(f2), 0, cm.M(f2), 0);
            this.h.setGravity(on6.a0 ? 5 : 3);
            viewGroup.addView(this.h);
            int i5 = 0;
            while (i5 < i) {
                LinearLayout k = le9.k(context, 0);
                this.h.addView(k, zdf.k(0.0f, 0.0f, 0.0f, i5 != i3 ? 7.0f : 0.0f, -2, -2));
                int i6 = i5 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i6] = textView4;
                int i7 = j6c.A6;
                m7c.X(textView4, i7, null);
                textViewArr[i6].setGravity(on6.a0 ? i4 : 3);
                textViewArr[i6].setTextSize(1, f4);
                int i8 = i5 + 1;
                textViewArr[i6].setText(String.format(on6.a0 ? ".%d" : "%d.", Integer.valueOf(i8)));
                textViewArr[i6].setTypeface(cm.o());
                int i9 = i6 + 1;
                TextView textView5 = new TextView(context);
                textViewArr[i9] = textView5;
                m7c.X(textView5, i7, null);
                textViewArr[i9].setGravity(on6.a0 ? 5 : 3);
                textViewArr[i9].setTextSize(1, f4);
                if (i5 == 0) {
                    m7c.G(textViewArr[i9], j6c.D6, null);
                    m7c.C(textViewArr[i9], j6c.E6, null);
                    String M0 = on6.M0(2131753878, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i9].setMovementMethod(new yl(b2));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new drc(on6.M0(2131753879, null), (a5c) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i9].setText(spannableStringBuilder);
                } else if (i5 == 1) {
                    textViewArr[i9].setText(on6.M0(2131753877, null));
                } else {
                    textViewArr[i9].setText(on6.M0(2131753876, null));
                }
                if (on6.a0) {
                    k.setGravity(5);
                    k.addView(textViewArr[i9], zdf.l(1.0f, 0, -2));
                    k.addView(textViewArr[i6], zdf.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    k.addView(textViewArr[i6], zdf.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    k.addView(textViewArr[i9], zdf.o(-2, -2));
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
        m7c.X(textView6, j6c.x6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(cm.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(cm.M(f), 0, cm.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        w8 w8Var = new w8(this, context);
        this.c = w8Var;
        nkf.b(w8Var, 0.02f, 1.2f);
        this.c.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
        this.c.setGravity(17);
        m7c.X(this.c, j6c.Bi, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(cm.o());
        w8 w8Var2 = this.c;
        int M = cm.M(f2);
        int i10 = j6c.zi;
        int v0 = j6c.v0(null, i10, false);
        m7c.R(w8Var2, j6c.g0(M, M, M, M, 0, v0, v0), null, m7c.M(i10), null);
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
                                x8Var.presentFragment(new mk1(le9.j(0, "step")), true);
                                break;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                alertDialog$Builder.a.V = on6.M0(2131746893, null);
                                alertDialog$Builder.a.X = on6.M0(2131746895, null);
                                alertDialog$Builder.j(on6.M0(2131752527, null), new r8(x8Var, (byte) 1));
                                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                x8Var.showDialog(alertDialog$Builder.a);
                                break;
                            } else if (b5 == 5) {
                                if (x8Var.getParentActivity() != null) {
                                    if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                        qc1.q0(x8Var.getParentActivity(), 1, new sud(x8Var, (byte) 3));
                                        break;
                                    } else {
                                        x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                        break;
                                    }
                                }
                            } else if (b5 == 6) {
                                x8Var.presentFragment(new PasscodeActivity(1), true);
                                uh6 uh6Var = x8Var.H;
                                if (uh6Var != null) {
                                    cm.f3(uh6Var);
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
                        ((ActionBarLayout) x8Var.getParentLayout()).j(true, false);
                        break;
                }
            }
        });
        if (b3 == 0) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.channel_create, v18.d3, v18.d3, null);
            this.e.setText(on6.M0(2131752437, null));
            this.f.setText(on6.M0(2131752438, null));
            this.c.setText(on6.M0(2131752439, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 3) {
            this.d.setVisibility(0);
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_change_number, v18.d3, v18.d3, null);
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
                                    x8Var.presentFragment(new mk1(le9.j(0, "step")), true);
                                    break;
                                } else if (b5 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                    alertDialog$Builder.a.V = on6.M0(2131746893, null);
                                    alertDialog$Builder.a.X = on6.M0(2131746895, null);
                                    alertDialog$Builder.j(on6.M0(2131752527, null), new r8(x8Var, (byte) 1));
                                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                    x8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b5 == 5) {
                                    if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            qc1.q0(x8Var.getParentActivity(), 1, new sud(x8Var, (byte) 3));
                                            break;
                                        } else {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b5 == 6) {
                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                    uh6 uh6Var = x8Var.H;
                                    if (uh6Var != null) {
                                        cm.f3(uh6Var);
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
                            ((ActionBarLayout) x8Var.getParentLayout()).j(true, false);
                            break;
                    }
                }
            });
            ztc userConfig = getUserConfig();
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(userConfig.n));
            if (X1 == null) {
                X1 = userConfig.f();
            }
            if (X1 != null) {
                this.d.setText(on6.a0("PhoneNumberKeepButton", null, 2131746890, cyb.i(new StringBuilder("+"), X1.phone, om8.g())));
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
                                    x8Var.presentFragment(new mk1(le9.j(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                    alertDialog$Builder.a.V = on6.M0(2131746893, null);
                                    alertDialog$Builder.a.X = on6.M0(2131746895, null);
                                    alertDialog$Builder.j(on6.M0(2131752527, null), new r8(x8Var, (byte) 1));
                                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                    x8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            qc1.q0(x8Var.getParentActivity(), 1, new sud(x8Var, (byte) 3));
                                            break;
                                        } else {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                    uh6 uh6Var = x8Var.H;
                                    if (uh6Var != null) {
                                        cm.f3(uh6Var);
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
                            ((ActionBarLayout) x8Var.getParentLayout()).j(true, false);
                            break;
                    }
                }
            });
            this.e.setText(on6.M0(2131746894, null));
            this.f.setText(cm.V2(on6.M0(2131746891, null)));
            this.c.setText(on6.M0(2131746894, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 5) {
            int[] iArr = new int[8];
            this.s = iArr;
            this.a.f(R.raw.qr_login, v18.E5, v18.E5, iArr);
            this.a.setScaleType(ImageView.ScaleType.CENTER);
            this.e.setText(on6.M0(2131753880, null));
            this.c.setText(on6.M0(2131753871, null));
            this.a.d();
        } else if (b3 == 6) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_passcode, v18.d3, v18.d3, null);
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
                                    x8Var.presentFragment(new mk1(le9.j(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(x8Var.getParentActivity());
                                    alertDialog$Builder.a.V = on6.M0(2131746893, null);
                                    alertDialog$Builder.a.X = on6.M0(2131746895, null);
                                    alertDialog$Builder.j(on6.M0(2131752527, null), new r8(x8Var, (byte) 1));
                                    alertDialog$Builder.g(on6.M0(2131752564, null), null);
                                    x8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (x8Var.getParentActivity() != null) {
                                        if (x8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            qc1.q0(x8Var.getParentActivity(), 1, new sud(x8Var, (byte) 3));
                                            break;
                                        } else {
                                            x8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    x8Var.presentFragment(new PasscodeActivity(1), true);
                                    uh6 uh6Var = x8Var.H;
                                    if (uh6Var != null) {
                                        cm.f3(uh6Var);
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
                            ((ActionBarLayout) x8Var.getParentLayout()).j(true, false);
                            break;
                    }
                }
            });
            this.e.setText(on6.M0(2131747263, null));
            this.f.setText(on6.M0(2131752517, null));
            this.c.setText(on6.M0(2131751114, null));
            this.a.d();
            this.x = true;
        }
        if (this.x) {
            this.c.setPadding(cm.M(34.0f), cm.M(8.0f), cm.M(34.0f), cm.M(8.0f));
            this.c.setTextSize(1, 15.0f);
        }
        l0();
        return this.fragmentView;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = j6c.A6;
        arrayList.add(new o7c(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.D6));
        arrayList.add(new o7c(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return lq2.h(j6c.v0(null, j6c.X5, true)) > 0.699999988079071d;
    }

    public final void l0() {
        int i = j6c.xi;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(j6c.yi);
        boolean z = this.K;
        int[] iArr = this.I;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.K = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(j6c.v0(null, j6c.Bi, false));
        int v0 = j6c.v0(null, j6c.zi, false);
        if (this.c.getBackground() == null) {
            w8 w8Var = this.c;
            int M = cm.M(24.0f);
            w8Var.setBackground(j6c.g0(M, M, M, M, 0, v0, v0));
        } else if (v0 != this.J) {
            j6c.F1(this.c.getBackground(), v0, true);
        }
        this.J = v0;
        int[] iArr2 = this.s;
        if (iArr2 == null || this.a == null) {
            return;
        }
        iArr2[0] = 3355443;
        iArr2[1] = j6c.v0(null, j6c.A6, false);
        int[] iArr3 = this.s;
        iArr3[2] = 16777215;
        int i2 = j6c.X5;
        iArr3[3] = j6c.v0(null, i2, false);
        int[] iArr4 = this.s;
        iArr4[4] = 5285866;
        iArr4[5] = j6c.v0(null, i, false);
        int[] iArr5 = this.s;
        iArr5[6] = 2170912;
        iArr5[7] = j6c.v0(null, i2, false);
        ei9 ei9Var = this.a;
        int[] iArr6 = this.s;
        bi9 bi9Var = ei9Var.b;
        if (bi9Var != null) {
            bi9Var.n = iArr6;
            bi9Var.C();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            qc1.q0(getParentActivity(), 1, new sud((Object) this, (byte) 3));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.X = cm.V2(on6.M0(2131746109, null));
        alertDialog$Builder.j(on6.M0(2131746906, null), new r8(this, b));
        alertDialog$Builder.g(on6.M0(2131751731, null), null);
        int i2 = j6c.F5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, j6c.v0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        l0();
    }
}
