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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class w8 extends e {
    public qb6 E;
    public final int[] F;
    public int G;
    public boolean H;
    public la9 a;
    public GradientDrawable b;
    public v8 c;
    public TextView d;
    public TextView e;
    public TextView f;
    public LinearLayout h;
    public final TextView[] n;
    public TextView r;
    public int[] s;
    public final byte w;
    public boolean x;
    public g64 y;

    /* JADX WARN: Multi-variable type inference failed */
    public w8(int i) {
        super(null);
        this.n = new TextView[6];
        this.F = new int[2];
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
            lxb.h(nwb.d6, null, aVar);
            this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
            lxb.l(this.actionBar, 1, nwb.v8, null);
            lxb.l(this.actionBar, 3, nwb.t8, null);
            this.actionBar.setCastShadows(false);
            this.actionBar.setAddToContainer(false);
            this.actionBar.setActionBarMenuOnItemClick(new t8(this, b2));
        }
        u8 u8Var = new u8(this, context, b2);
        this.fragmentView = u8Var;
        lxb.h(nwb.d6, null, u8Var);
        ViewGroup viewGroup = (ViewGroup) this.fragmentView;
        viewGroup.setOnTouchListener(new r8((byte) 0));
        a aVar2 = this.actionBar;
        if (aVar2 != null) {
            viewGroup.addView(aVar2);
        }
        la9 la9Var = new la9(context);
        this.a = la9Var;
        viewGroup.addView(la9Var);
        TextView textView = new TextView(context);
        this.e = textView;
        int i2 = nwb.G6;
        lxb.X(textView, i2, null);
        this.e.setGravity(1);
        this.e.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
        this.e.setTextSize(1, 24.0f);
        viewGroup.addView(this.e);
        TextView textView2 = new TextView(context);
        this.d = textView2;
        byte b3 = this.w;
        if (b3 == 3) {
            i2 = nwb.Di;
        }
        lxb.X(textView2, i2, null);
        this.d.setGravity(1);
        float f4 = 15.0f;
        this.d.setTextSize(1, 15.0f);
        this.d.setSingleLine(true);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
        this.d.setVisibility(8);
        viewGroup.addView(this.d);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        lxb.X(textView3, nwb.D6, null);
        this.f.setGravity(1);
        this.f.setLineSpacing(bm.M(2.0f), 1.0f);
        this.f.setTextSize(1, 15.0f);
        if (b3 == 6 || b3 == 3) {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(bm.M(48.0f), 0, bm.M(48.0f), 0);
        } else {
            f = 32.0f;
            f2 = 24.0f;
            this.f.setPadding(bm.M(32.0f), 0, bm.M(32.0f), 0);
        }
        viewGroup.addView(this.f);
        int i3 = 2;
        int i4 = 5;
        if (b3 == 5) {
            LinearLayout linearLayout = new LinearLayout(context);
            this.h = linearLayout;
            linearLayout.setOrientation(1);
            f3 = 2.0f;
            this.h.setPadding(bm.M(f2), 0, bm.M(f2), 0);
            this.h.setGravity(kh6.a0 ? 5 : 3);
            viewGroup.addView(this.h);
            int i5 = 0;
            while (i5 < i) {
                LinearLayout j = op9.j(context, 0);
                this.h.addView(j, k1f.k(0.0f, 0.0f, 0.0f, i5 != i3 ? 7.0f : 0.0f, -2, -2));
                int i6 = i5 << 1;
                TextView textView4 = new TextView(context);
                TextView[] textViewArr = this.n;
                textViewArr[i6] = textView4;
                int i7 = nwb.G6;
                lxb.X(textView4, i7, null);
                textViewArr[i6].setGravity(kh6.a0 ? i4 : 3);
                textViewArr[i6].setTextSize(1, f4);
                int i8 = i5 + 1;
                textViewArr[i6].setText(String.format(kh6.a0 ? ".%d" : "%d.", Integer.valueOf(i8)));
                textViewArr[i6].setTypeface(bm.o());
                int i9 = i6 + 1;
                TextView textView5 = new TextView(context);
                textViewArr[i9] = textView5;
                lxb.X(textView5, i7, null);
                textViewArr[i9].setGravity(kh6.a0 ? 5 : 3);
                textViewArr[i9].setTextSize(1, f4);
                if (i5 == 0) {
                    lxb.G(textViewArr[i9], nwb.J6, null);
                    lxb.C(textViewArr[i9], nwb.K6, null);
                    String M0 = kh6.M0(2131753877, null);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1 && indexOf != lastIndexOf) {
                        textViewArr[i9].setMovementMethod(new xl(b2));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new wgc(kh6.M0(2131753878, null), (fvb) null), indexOf, lastIndexOf - 1, 33);
                    }
                    textViewArr[i9].setText(spannableStringBuilder);
                } else if (i5 == 1) {
                    textViewArr[i9].setText(kh6.M0(2131753876, null));
                } else {
                    textViewArr[i9].setText(kh6.M0(2131753875, null));
                }
                if (kh6.a0) {
                    j.setGravity(5);
                    j.addView(textViewArr[i9], k1f.l(1.0f, 0, -2));
                    j.addView(textViewArr[i6], k1f.k(4.0f, 0.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    j.addView(textViewArr[i6], k1f.k(0.0f, 0.0f, 4.0f, 0.0f, -2, -2));
                    j.addView(textViewArr[i9], k1f.o(-2, -2));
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
        lxb.X(textView6, nwb.D6, null);
        this.r.setGravity(1);
        this.r.setLineSpacing(bm.M(f3), 1.0f);
        this.r.setTextSize(1, 13.0f);
        this.r.setVisibility(8);
        this.r.setPadding(bm.M(f), 0, bm.M(f), 0);
        viewGroup.addView(this.r);
        this.b = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, null);
        v8 v8Var = new v8(this, context);
        this.c = v8Var;
        w7f.b(v8Var, 0.02f, 1.2f);
        this.c.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        this.c.setGravity(17);
        lxb.X(this.c, nwb.Hi, null);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(bm.o());
        v8 v8Var2 = this.c;
        int M = bm.M(f2);
        int i10 = nwb.Fi;
        int x0 = nwb.x0(null, i10, false);
        lxb.R(v8Var2, nwb.i0(M, M, M, M, 0, x0, x0), null, lxb.M(i10), null);
        viewGroup.addView(this.c);
        this.c.setOnClickListener(new View.OnClickListener(this) { // from class: s8
            public final /* synthetic */ w8 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b2;
                w8 w8Var = this.b;
                switch (b4) {
                    case 0:
                        if (w8Var.getParentActivity() != null) {
                            byte b5 = w8Var.w;
                            if (b5 == 0) {
                                w8Var.presentFragment(new rj1(j07.j(0, "step")), true);
                                break;
                            } else if (b5 == 3) {
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w8Var.getParentActivity());
                                alertDialog$Builder.a.S = kh6.M0(2131746953, null);
                                alertDialog$Builder.a.U = kh6.M0(2131746955, null);
                                alertDialog$Builder.j(kh6.M0(2131752526, null), new q8(w8Var, (byte) 1));
                                alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                w8Var.showDialog(alertDialog$Builder.a);
                                break;
                            } else if (b5 == 5) {
                                if (w8Var.getParentActivity() != null) {
                                    if (w8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                        wb1.j0(w8Var.getParentActivity(), 1, new fid(w8Var, (byte) 3));
                                        break;
                                    } else {
                                        w8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                        break;
                                    }
                                }
                            } else if (b5 == 6) {
                                w8Var.presentFragment(new PasscodeActivity(1), true);
                                qb6 qb6Var = w8Var.E;
                                if (qb6Var != null) {
                                    bm.f3(qb6Var);
                                    w8Var.E = null;
                                    break;
                                }
                            }
                        }
                        break;
                    case 1:
                        if (!w8Var.a.getAnimatedDrawable().l0) {
                            w8Var.a.getAnimatedDrawable().J(0, false, false);
                            w8Var.a.d();
                            break;
                        }
                        break;
                    case 2:
                        if (!w8Var.a.getAnimatedDrawable().l0) {
                            w8Var.a.getAnimatedDrawable().J(0, false, false);
                            w8Var.a.d();
                            break;
                        }
                        break;
                    default:
                        ((ActionBarLayout) w8Var.getParentLayout()).j(true, false);
                        break;
                }
            }
        });
        if (b3 == 0) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.channel_create, dv7.d3, dv7.d3, null);
            this.e.setText(kh6.M0(2131752436, null));
            this.f.setText(kh6.M0(2131752437, null));
            this.c.setText(kh6.M0(2131752438, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 3) {
            this.d.setVisibility(0);
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_change_number, dv7.d3, dv7.d3, null);
            final byte b4 = 2;
            this.a.setOnClickListener(new View.OnClickListener(this) { // from class: s8
                public final /* synthetic */ w8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b4;
                    w8 w8Var = this.b;
                    switch (b42) {
                        case 0:
                            if (w8Var.getParentActivity() != null) {
                                byte b5 = w8Var.w;
                                if (b5 == 0) {
                                    w8Var.presentFragment(new rj1(j07.j(0, "step")), true);
                                    break;
                                } else if (b5 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w8Var.getParentActivity());
                                    alertDialog$Builder.a.S = kh6.M0(2131746953, null);
                                    alertDialog$Builder.a.U = kh6.M0(2131746955, null);
                                    alertDialog$Builder.j(kh6.M0(2131752526, null), new q8(w8Var, (byte) 1));
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                    w8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b5 == 5) {
                                    if (w8Var.getParentActivity() != null) {
                                        if (w8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            wb1.j0(w8Var.getParentActivity(), 1, new fid(w8Var, (byte) 3));
                                            break;
                                        } else {
                                            w8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b5 == 6) {
                                    w8Var.presentFragment(new PasscodeActivity(1), true);
                                    qb6 qb6Var = w8Var.E;
                                    if (qb6Var != null) {
                                        bm.f3(qb6Var);
                                        w8Var.E = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!w8Var.a.getAnimatedDrawable().l0) {
                                w8Var.a.getAnimatedDrawable().J(0, false, false);
                                w8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!w8Var.a.getAnimatedDrawable().l0) {
                                w8Var.a.getAnimatedDrawable().J(0, false, false);
                                w8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) w8Var.getParentLayout()).j(true, false);
                            break;
                    }
                }
            });
            njc userConfig = getUserConfig();
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(userConfig.n));
            if (X1 == null) {
                X1 = userConfig.f();
            }
            if (X1 != null) {
                this.d.setText(kh6.a0("PhoneNumberKeepButton", null, 2131746950, kwb.k(new StringBuilder("+"), X1.phone, ze8.g())));
            }
            final byte b5 = 3;
            this.d.setOnClickListener(new View.OnClickListener(this) { // from class: s8
                public final /* synthetic */ w8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b5;
                    w8 w8Var = this.b;
                    switch (b42) {
                        case 0:
                            if (w8Var.getParentActivity() != null) {
                                byte b52 = w8Var.w;
                                if (b52 == 0) {
                                    w8Var.presentFragment(new rj1(j07.j(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w8Var.getParentActivity());
                                    alertDialog$Builder.a.S = kh6.M0(2131746953, null);
                                    alertDialog$Builder.a.U = kh6.M0(2131746955, null);
                                    alertDialog$Builder.j(kh6.M0(2131752526, null), new q8(w8Var, (byte) 1));
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                    w8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (w8Var.getParentActivity() != null) {
                                        if (w8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            wb1.j0(w8Var.getParentActivity(), 1, new fid(w8Var, (byte) 3));
                                            break;
                                        } else {
                                            w8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    w8Var.presentFragment(new PasscodeActivity(1), true);
                                    qb6 qb6Var = w8Var.E;
                                    if (qb6Var != null) {
                                        bm.f3(qb6Var);
                                        w8Var.E = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!w8Var.a.getAnimatedDrawable().l0) {
                                w8Var.a.getAnimatedDrawable().J(0, false, false);
                                w8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!w8Var.a.getAnimatedDrawable().l0) {
                                w8Var.a.getAnimatedDrawable().J(0, false, false);
                                w8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) w8Var.getParentLayout()).j(true, false);
                            break;
                    }
                }
            });
            this.e.setText(kh6.M0(2131746954, null));
            this.f.setText(bm.V2(kh6.M0(2131746951, null)));
            this.c.setText(kh6.M0(2131746954, null));
            this.a.d();
            this.x = true;
        } else if (b3 == 5) {
            int[] iArr = new int[8];
            this.s = iArr;
            this.a.f(R.raw.qr_login, dv7.E5, dv7.E5, iArr);
            this.a.setScaleType(ImageView.ScaleType.CENTER);
            this.e.setText(kh6.M0(2131753879, null));
            this.c.setText(kh6.M0(2131753870, null));
            this.a.d();
        } else if (b3 == 6) {
            this.a.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.a.f(R.raw.utyan_passcode, dv7.d3, dv7.d3, null);
            this.a.setFocusable(false);
            this.a.setOnClickListener(new View.OnClickListener(this) { // from class: s8
                public final /* synthetic */ w8 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    byte b42 = b;
                    w8 w8Var = this.b;
                    switch (b42) {
                        case 0:
                            if (w8Var.getParentActivity() != null) {
                                byte b52 = w8Var.w;
                                if (b52 == 0) {
                                    w8Var.presentFragment(new rj1(j07.j(0, "step")), true);
                                    break;
                                } else if (b52 == 3) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(w8Var.getParentActivity());
                                    alertDialog$Builder.a.S = kh6.M0(2131746953, null);
                                    alertDialog$Builder.a.U = kh6.M0(2131746955, null);
                                    alertDialog$Builder.j(kh6.M0(2131752526, null), new q8(w8Var, (byte) 1));
                                    alertDialog$Builder.g(kh6.M0(2131752563, null), null);
                                    w8Var.showDialog(alertDialog$Builder.a);
                                    break;
                                } else if (b52 == 5) {
                                    if (w8Var.getParentActivity() != null) {
                                        if (w8Var.getParentActivity().checkSelfPermission("android.permission.CAMERA") == 0) {
                                            wb1.j0(w8Var.getParentActivity(), 1, new fid(w8Var, (byte) 3));
                                            break;
                                        } else {
                                            w8Var.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 34);
                                            break;
                                        }
                                    }
                                } else if (b52 == 6) {
                                    w8Var.presentFragment(new PasscodeActivity(1), true);
                                    qb6 qb6Var = w8Var.E;
                                    if (qb6Var != null) {
                                        bm.f3(qb6Var);
                                        w8Var.E = null;
                                        break;
                                    }
                                }
                            }
                            break;
                        case 1:
                            if (!w8Var.a.getAnimatedDrawable().l0) {
                                w8Var.a.getAnimatedDrawable().J(0, false, false);
                                w8Var.a.d();
                                break;
                            }
                            break;
                        case 2:
                            if (!w8Var.a.getAnimatedDrawable().l0) {
                                w8Var.a.getAnimatedDrawable().J(0, false, false);
                                w8Var.a.d();
                                break;
                            }
                            break;
                        default:
                            ((ActionBarLayout) w8Var.getParentLayout()).j(true, false);
                            break;
                    }
                }
            });
            this.e.setText(kh6.M0(2131747323, null));
            this.f.setText(kh6.M0(2131752516, null));
            this.c.setText(kh6.M0(2131751113, null));
            this.a.d();
            this.x = true;
        }
        if (this.x) {
            this.c.setPadding(bm.M(34.0f), bm.M(8.0f), bm.M(34.0f), bm.M(8.0f));
            this.c.setTextSize(1, 15.0f);
        }
        e0();
        return this.fragmentView;
    }

    public final void e0() {
        int i = nwb.Di;
        int themedColor = getThemedColor(i);
        int themedColor2 = getThemedColor(nwb.Ei);
        boolean z = this.H;
        int[] iArr = this.F;
        if (!z || iArr[0] != themedColor || iArr[1] != themedColor2) {
            iArr[0] = themedColor;
            iArr[1] = themedColor2;
            this.H = true;
            this.b.setColors(iArr);
        }
        this.c.setTextColor(nwb.x0(null, nwb.Hi, false));
        int x0 = nwb.x0(null, nwb.Fi, false);
        if (this.c.getBackground() == null) {
            v8 v8Var = this.c;
            int M = bm.M(24.0f);
            v8Var.setBackground(nwb.i0(M, M, M, M, 0, x0, x0));
        } else if (x0 != this.G) {
            nwb.H1(this.c.getBackground(), x0, true);
        }
        this.G = x0;
        int[] iArr2 = this.s;
        if (iArr2 == null || this.a == null) {
            return;
        }
        iArr2[0] = 3355443;
        iArr2[1] = nwb.x0(null, nwb.G6, false);
        int[] iArr3 = this.s;
        iArr3[2] = 16777215;
        int i2 = nwb.d6;
        iArr3[3] = nwb.x0(null, i2, false);
        int[] iArr4 = this.s;
        iArr4[4] = 5285866;
        iArr4[5] = nwb.x0(null, i, false);
        int[] iArr5 = this.s;
        iArr5[6] = 2170912;
        iArr5[7] = nwb.x0(null, i2, false);
        la9 la9Var = this.a;
        int[] iArr6 = this.s;
        ia9 ia9Var = la9Var.b;
        if (ia9Var != null) {
            ia9Var.n = iArr6;
            ia9Var.C();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        TextView[] textViewArr = this.n;
        TextView textView = textViewArr[0];
        int i = nwb.G6;
        arrayList.add(new nxb(textView, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(textViewArr[1], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(textViewArr[1], 2, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.J6));
        arrayList.add(new nxb(textViewArr[2], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(textViewArr[3], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(textViewArr[4], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(textViewArr[5], 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return vo2.h(nwb.x0(null, nwb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (getParentActivity() == null || i != 34) {
            return;
        }
        byte b = 0;
        if (iArr.length > 0 && iArr[0] == 0) {
            wb1.j0(getParentActivity(), 1, new fid(this, (byte) 3));
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.a.U = bm.V2(kh6.M0(2131746169, null));
        alertDialog$Builder.j(kh6.M0(2131746966, null), new q8(this, b));
        alertDialog$Builder.g(kh6.M0(2131751730, null), null);
        int i2 = nwb.L5;
        alertDialog$Builder.l(R.raw.permission_request_camera, 72, nwb.x0(null, i2, false), null);
        alertDialog$Builder.m(i2, null);
        alertDialog$Builder.o();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        e0();
    }
}
