// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class va3 extends la {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ va3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        switch (this.d) {
            case 0:
                sa3 sa3Var = (sa3) ((xa3) this.e).k3.get(pd9Var.b());
                int i = sa3Var.a;
                if (i != 5) {
                    if (i != 2 || sa3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = pd9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // sc9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((xa3) obj).k3.size();
            case 1:
                return ((pc6) obj).s.size();
            default:
                return ((s99) obj).d.size();
        }
    }

    @Override // sc9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((sa3) ((xa3) obj).k3.get(i)).a;
            case 1:
                ArrayList arrayList = ((pc6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((jc6) arrayList.get(i)).a;
            default:
                return ((i99) ((s99) obj).d.get(i)).a;
        }
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                xa3 xa3Var = (xa3) obj;
                ArrayList arrayList = xa3Var.k3;
                int b2 = pd9Var.b();
                View view = pd9Var.a;
                sa3 sa3Var = (sa3) arrayList.get(b2);
                int i2 = pd9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((ya3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((qqb) view).k(sa3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((hj5) view).setText(sa3Var.f);
                                    break;
                                }
                            } else {
                                ((grb) view).setText(sa3Var.f);
                                break;
                            }
                        } else {
                            qa3 qa3Var = (qa3) view;
                            int i3 = sa3Var.d;
                            int i4 = sa3Var.e;
                            int i5 = sa3Var.c;
                            CharSequence charSequence = sa3Var.f;
                            String str = sa3Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((sa3) arrayList.get(i6)).a == i2;
                            ImageView imageView = qa3Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = wtb.I.o();
                                r97 r97Var = new r97((byte) 1);
                                r97Var.b(i3, i4);
                                r97Var.b = o;
                                imageView.setBackground(r97Var);
                                imageView.setImageResource(i5);
                            }
                            qa3Var.b.setText(charSequence);
                            qa3Var.d.setText(str);
                            qa3Var.e = z;
                            qa3Var.setWillNotDraw(!z);
                            int i7 = sa3Var.h;
                            if (i7 >= 0) {
                                wa3[] wa3VarArr = xa3Var.o3;
                                if (i7 >= wa3VarArr.length || wa3VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(xa3Var.q3[i7]);
                                }
                            }
                            ImageView imageView2 = qa3Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(k63.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((za3) view).a.setText(sa3Var.f);
                        break;
                    }
                } else {
                    y61 y61Var = (y61) view;
                    if (xa3Var.o3 != null) {
                        y61Var.e(xa3Var.r3, xa3Var.f3, xa3Var.p3);
                    }
                    xa3Var.f3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((pc6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    jc6 jc6Var = (jc6) arrayList2.get(i);
                    int i8 = pd9Var.f;
                    View view2 = pd9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        qqb qqbVar = (qqb) view2;
                                        if (jc6Var.f) {
                                            qqbVar.l(jc6Var.c, ah7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((jc6) arrayList2.get(i9)).a != 2;
                                    oc6 oc6Var = (oc6) view2;
                                    Switch r2 = oc6Var.f;
                                    ImageView imageView3 = oc6Var.e;
                                    vn vnVar = oc6Var.d;
                                    ImageView imageView4 = oc6Var.a;
                                    xb xbVar = oc6Var.c;
                                    int i10 = jc6Var.a;
                                    String str2 = jc6Var.c;
                                    int i11 = jc6Var.e;
                                    ei2 ei2Var = oc6Var.h;
                                    if (i10 == 3) {
                                        ei2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(jc6Var.d);
                                        xbVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        oc6Var.w = z3;
                                        if (z3) {
                                            oc6Var.c(jc6Var, false);
                                            vnVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            vnVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        xbVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(hc6.e(i11), false);
                                        oc6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        ei2Var.setVisibility(0);
                                        ei2Var.a(hc6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        vnVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        xbVar.setText(str2);
                                        xbVar.setTranslationX(pl.M(41.0f) * (qf6.a0 ? -2.2f : 1.0f));
                                        oc6Var.w = false;
                                        oc6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) oc6Var.b.getLayoutParams();
                                    if (jc6Var.a == 3) {
                                        f = (qf6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = pl.M(f);
                                    oc6Var.n = z2;
                                    oc6Var.setWillNotDraw((z2 || oc6Var.r) ? false : true);
                                    oc6Var.b(hc6.f(), false);
                                    break;
                                }
                            } else {
                                grb grbVar = (grb) view2;
                                String str3 = jc6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    grbVar.setFixedSize(12);
                                } else {
                                    grbVar.setFixedSize(0);
                                }
                                grbVar.setText(str3);
                                grbVar.setContentDescription(str3);
                                grbVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((nc6) view2).a();
                            break;
                        }
                    } else {
                        ((hj5) view2).setText(jc6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = pd9Var.f;
                if (i12 == 0 || i12 == 3) {
                    q99 q99Var = (q99) pd9Var.a;
                    q99Var.setScaleX(1.0f);
                    q99Var.setScaleY(1.0f);
                    q99Var.d(i, ((i99) ((s99) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                xa3 xa3Var = (xa3) obj;
                stb stbVar = xa3Var.o2;
                if (i == 0) {
                    Context context = xa3Var.getContext();
                    int[] iArr = ab3.s;
                    ua3 ua3Var = new ua3(this, context, iArr.length, iArr, ab3.w);
                    xa3Var.v3 = ua3Var;
                    ua3Var.setInterceptTouch(false);
                    View view4 = xa3Var.v3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = xa3Var.getContext();
                    za3 za3Var = new za3(context2);
                    TextView textView = new TextView(context2);
                    za3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    uub.X(textView, wtb.y6, null);
                    za3Var.addView(textView, sye.d(-1, -2.0f, es7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    za3Var.setTag(-33024);
                    view = za3Var;
                } else if (i == 3) {
                    view = new grb(xa3Var.getContext());
                } else if (i == 4) {
                    View hj5Var = new hj5(xa3Var.getContext());
                    uub.h(wtb.d6, stbVar, hj5Var);
                    view = hj5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        ya3 ya3Var = new ya3(xa3Var.getContext());
                        ya3Var.a = new Path();
                        Paint paint = new Paint(1);
                        ya3Var.b = paint;
                        ya3Var.c = true;
                        paint.setShadowLayer(pl.M(1.0f), 0.0f, pl.M(-0.66f), 251658240);
                        paint.setColor(wtb.w0(null, wtb.d6, false));
                        view = ya3Var;
                    } else if (i != 7) {
                        view = new qa3(xa3Var.w3, xa3Var.getContext());
                    } else {
                        View i82Var = new i82(xa3Var.getContext(), b4);
                        int i2 = wtb.d6;
                        int i3 = xa3.x3;
                        uub.h(i2, xa3Var.o2, i82Var);
                        view = i82Var;
                    }
                } else {
                    qqb qqbVar = new qqb(xa3Var.getContext());
                    uub.W(qqbVar.getTextView(), wtb.p7, stbVar);
                    uub.h(wtb.d6, stbVar, qqbVar);
                    view = qqbVar;
                }
                return new wb9(view);
            case 1:
                pc6 pc6Var = (pc6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new hj5(context3);
                } else if (i == 1) {
                    view3 = new nc6(pc6Var, context3);
                } else if (i == 2) {
                    view3 = new ic6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new oc6(pc6Var, context3);
                } else if (i == 5) {
                    view3 = new qqb(23, null, context3, false, true);
                }
                return new wb9(view3);
            default:
                s99 s99Var = (s99) obj;
                if (i == 1) {
                    s99Var.S = new FrameLayout(s99Var.getContext());
                    iq8 iq8Var = new iq8(0, null, s99Var.getContext());
                    s99Var.v0 = iq8Var;
                    int w0 = wtb.w0(null, wtb.F8, false);
                    int i4 = wtb.h5;
                    iq8Var.setColor(mo2.f(0.7f, w0, wtb.w0(null, i4, false)));
                    uub.s(s99Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    s99Var.v0.setScaleX(0.0f);
                    s99Var.v0.setScaleY(0.0f);
                    s99Var.v0.setPadding(pl.M(1.0f), pl.M(1.0f), pl.M(1.0f), pl.M(1.0f));
                    s99Var.S.addView(s99Var.v0, sye.e(26, 26, 17));
                    s99Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: h99
                        public final /* synthetic */ va3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            va3 va3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    s99 s99Var2 = (s99) va3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new dq8(s99Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((s99) va3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = s99Var.S;
                } else if (i != 2) {
                    view2 = new q99(s99Var, s99Var.getContext());
                } else {
                    s99Var.T = new fu(s99Var, s99Var.getContext());
                    i73 i73Var = new i73(s99Var, s99Var.getContext());
                    s99Var.w0 = i73Var;
                    i73Var.setImageResource(R.drawable.msg_reactions_expand);
                    s99Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = s99Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        s99Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        uub.s(s99Var.w0, wtb.h5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    i73 i73Var2 = s99Var.w0;
                    int M = pl.M(28.0f);
                    int i5 = wtb.i6;
                    uub.R(i73Var2, wtb.h0(M, 0, mo2.o(wtb.w0(null, i5, false), 40)), null, uub.g(i5, 40), null);
                    s99Var.w0.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
                    s99Var.w0.setContentDescription(qf6.M0(2131754879, null));
                    s99Var.T.addView(s99Var.w0, sye.e(30, 30, 17));
                    s99Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: h99
                        public final /* synthetic */ va3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            va3 va3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    s99 s99Var2 = (s99) va3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new dq8(s99Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((s99) va3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = s99Var.T;
                }
                int topOffset = ((s99Var.getLayoutParams().height - ((int) s99Var.getTopOffset())) - s99Var.getPaddingTop()) - s99Var.getPaddingBottom();
                view2.setLayoutParams(new bd9(topOffset - pl.M(12.0f), topOffset));
                return new wb9(view2);
        }
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((s99) this.e).d;
                int i = pd9Var.f;
                if ((i == 0 || i == 3) && (b = pd9Var.b()) >= 0 && b < arrayList.size()) {
                    ((q99) pd9Var.a).f(((i99) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
