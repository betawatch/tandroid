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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class za3 extends na {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ za3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        switch (this.d) {
            case 0:
                wa3 wa3Var = (wa3) ((bb3) this.e).l3.get(ef9Var.b());
                int i = wa3Var.a;
                if (i != 5) {
                    if (i != 2 || wa3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = ef9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // ie9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((bb3) obj).l3.size();
            case 1:
                return ((ed6) obj).s.size();
            default:
                return ((ib9) obj).d.size();
        }
    }

    @Override // ie9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((wa3) ((bb3) obj).l3.get(i)).a;
            case 1:
                ArrayList arrayList = ((ed6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((yc6) arrayList.get(i)).a;
            default:
                return ((za9) ((ib9) obj).d.get(i)).a;
        }
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                bb3 bb3Var = (bb3) obj;
                ArrayList arrayList = bb3Var.l3;
                int b2 = ef9Var.b();
                View view = ef9Var.a;
                wa3 wa3Var = (wa3) arrayList.get(b2);
                int i2 = ef9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((cb3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((ksb) view).k(wa3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((vj5) view).setText(wa3Var.f);
                                    break;
                                }
                            } else {
                                ((atb) view).setText(wa3Var.f);
                                break;
                            }
                        } else {
                            ua3 ua3Var = (ua3) view;
                            int i3 = wa3Var.d;
                            int i4 = wa3Var.e;
                            int i5 = wa3Var.c;
                            CharSequence charSequence = wa3Var.f;
                            String str = wa3Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((wa3) arrayList.get(i6)).a == i2;
                            ImageView imageView = ua3Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = svb.I.o();
                                ha7 ha7Var = new ha7((byte) 1);
                                ha7Var.b(i3, i4);
                                ha7Var.b = o;
                                imageView.setBackground(ha7Var);
                                imageView.setImageResource(i5);
                            }
                            ua3Var.b.setText(charSequence);
                            ua3Var.d.setText(str);
                            ua3Var.e = z;
                            ua3Var.setWillNotDraw(!z);
                            int i7 = wa3Var.h;
                            if (i7 >= 0) {
                                ab3[] ab3VarArr = bb3Var.p3;
                                if (i7 >= ab3VarArr.length || ab3VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(bb3Var.r3[i7]);
                                }
                            }
                            ImageView imageView2 = ua3Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(n63.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((db3) view).a.setText(wa3Var.f);
                        break;
                    }
                } else {
                    d71 d71Var = (d71) view;
                    if (bb3Var.p3 != null) {
                        d71Var.e(bb3Var.s3, bb3Var.g3, bb3Var.q3);
                    }
                    bb3Var.g3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((ed6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    yc6 yc6Var = (yc6) arrayList2.get(i);
                    int i8 = ef9Var.f;
                    View view2 = ef9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        ksb ksbVar = (ksb) view2;
                                        if (yc6Var.f) {
                                            ksbVar.l(yc6Var.c, qh7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((yc6) arrayList2.get(i9)).a != 2;
                                    dd6 dd6Var = (dd6) view2;
                                    Switch r2 = dd6Var.f;
                                    ImageView imageView3 = dd6Var.e;
                                    ao aoVar = dd6Var.d;
                                    ImageView imageView4 = dd6Var.a;
                                    zb zbVar = dd6Var.c;
                                    int i10 = yc6Var.a;
                                    String str2 = yc6Var.c;
                                    int i11 = yc6Var.e;
                                    ii2 ii2Var = dd6Var.h;
                                    if (i10 == 3) {
                                        ii2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(yc6Var.d);
                                        zbVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        dd6Var.w = z3;
                                        if (z3) {
                                            dd6Var.c(yc6Var, false);
                                            aoVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            aoVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        zbVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(wc6.e(i11), false);
                                        dd6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        ii2Var.setVisibility(0);
                                        ii2Var.a(wc6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        aoVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        zbVar.setText(str2);
                                        zbVar.setTranslationX(ul.M(41.0f) * (fg6.a0 ? -2.2f : 1.0f));
                                        dd6Var.w = false;
                                        dd6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dd6Var.b.getLayoutParams();
                                    if (yc6Var.a == 3) {
                                        f = (fg6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = ul.M(f);
                                    dd6Var.n = z2;
                                    dd6Var.setWillNotDraw((z2 || dd6Var.r) ? false : true);
                                    dd6Var.b(wc6.f(), false);
                                    break;
                                }
                            } else {
                                atb atbVar = (atb) view2;
                                String str3 = yc6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    atbVar.setFixedSize(12);
                                } else {
                                    atbVar.setFixedSize(0);
                                }
                                atbVar.setText(str3);
                                atbVar.setContentDescription(str3);
                                atbVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((cd6) view2).a();
                            break;
                        }
                    } else {
                        ((vj5) view2).setText(yc6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = ef9Var.f;
                if (i12 == 0 || i12 == 3) {
                    gb9 gb9Var = (gb9) ef9Var.a;
                    gb9Var.setScaleX(1.0f);
                    gb9Var.setScaleY(1.0f);
                    gb9Var.d(i, ((za9) ((ib9) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                bb3 bb3Var = (bb3) obj;
                nvb nvbVar = bb3Var.o2;
                if (i == 0) {
                    Context context = bb3Var.getContext();
                    int[] iArr = eb3.s;
                    ya3 ya3Var = new ya3(this, context, iArr.length, iArr, eb3.w);
                    bb3Var.w3 = ya3Var;
                    ya3Var.setInterceptTouch(false);
                    View view4 = bb3Var.w3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = bb3Var.getContext();
                    db3 db3Var = new db3(context2);
                    TextView textView = new TextView(context2);
                    db3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    qwb.X(textView, svb.y6, null);
                    db3Var.addView(textView, n0f.d(-1, -2.0f, yt7.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    db3Var.setTag(-33024);
                    view = db3Var;
                } else if (i == 3) {
                    view = new atb(bb3Var.getContext());
                } else if (i == 4) {
                    View vj5Var = new vj5(bb3Var.getContext());
                    qwb.h(svb.d6, nvbVar, vj5Var);
                    view = vj5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        cb3 cb3Var = new cb3(bb3Var.getContext());
                        cb3Var.a = new Path();
                        Paint paint = new Paint(1);
                        cb3Var.b = paint;
                        cb3Var.c = true;
                        paint.setShadowLayer(ul.M(1.0f), 0.0f, ul.M(-0.66f), 251658240);
                        paint.setColor(svb.x0(null, svb.d6, false));
                        view = cb3Var;
                    } else if (i != 7) {
                        view = new ua3(bb3Var.x3, bb3Var.getContext());
                    } else {
                        View m82Var = new m82(bb3Var.getContext(), b4);
                        int i2 = svb.d6;
                        int i3 = bb3.y3;
                        qwb.h(i2, bb3Var.o2, m82Var);
                        view = m82Var;
                    }
                } else {
                    ksb ksbVar = new ksb(bb3Var.getContext());
                    qwb.W(ksbVar.getTextView(), svb.p7, nvbVar);
                    qwb.h(svb.d6, nvbVar, ksbVar);
                    view = ksbVar;
                }
                return new md9(view);
            case 1:
                ed6 ed6Var = (ed6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new vj5(context3);
                } else if (i == 1) {
                    view3 = new cd6(ed6Var, context3);
                } else if (i == 2) {
                    view3 = new xc6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new dd6(ed6Var, context3);
                } else if (i == 5) {
                    view3 = new ksb(23, null, context3, false, true);
                }
                return new md9(view3);
            default:
                ib9 ib9Var = (ib9) obj;
                if (i == 1) {
                    ib9Var.S = new FrameLayout(ib9Var.getContext());
                    yr8 yr8Var = new yr8(0, null, ib9Var.getContext());
                    ib9Var.v0 = yr8Var;
                    int x0 = svb.x0(null, svb.F8, false);
                    int i4 = svb.h5;
                    yr8Var.setColor(qo2.f(0.7f, x0, svb.x0(null, i4, false)));
                    qwb.s(ib9Var.v0, i4, null, PorterDuff.Mode.MULTIPLY);
                    ib9Var.v0.setScaleX(0.0f);
                    ib9Var.v0.setScaleY(0.0f);
                    ib9Var.v0.setPadding(ul.M(1.0f), ul.M(1.0f), ul.M(1.0f), ul.M(1.0f));
                    ib9Var.S.addView(ib9Var.v0, n0f.e(26, 26, 17));
                    ib9Var.v0.setOnClickListener(new View.OnClickListener(this) { // from class: ya9
                        public final /* synthetic */ za3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            za3 za3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    ib9 ib9Var2 = (ib9) za3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new tr8(ib9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((ib9) za3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = ib9Var.S;
                } else if (i != 2) {
                    view2 = new gb9(ib9Var, ib9Var.getContext());
                } else {
                    ib9Var.T = new ku(ib9Var, ib9Var.getContext());
                    l73 l73Var = new l73(ib9Var, ib9Var.getContext());
                    ib9Var.w0 = l73Var;
                    l73Var.setImageResource(R.drawable.msg_reactions_expand);
                    ib9Var.w0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = ib9Var.N0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        ib9Var.w0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        qwb.s(ib9Var.w0, svb.h5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    l73 l73Var2 = ib9Var.w0;
                    int M = ul.M(28.0f);
                    int i5 = svb.i6;
                    qwb.R(l73Var2, svb.h0(M, 0, qo2.o(svb.x0(null, i5, false), 40)), null, qwb.g(i5, 40), null);
                    ib9Var.w0.setPadding(ul.M(2.0f), ul.M(2.0f), ul.M(2.0f), ul.M(2.0f));
                    ib9Var.w0.setContentDescription(fg6.M0(2131754879, null));
                    ib9Var.T.addView(ib9Var.w0, n0f.e(30, 30, 17));
                    ib9Var.w0.setOnClickListener(new View.OnClickListener(this) { // from class: ya9
                        public final /* synthetic */ za3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            za3 za3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    ib9 ib9Var2 = (ib9) za3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new tr8(ib9Var2.u0, 4, true).show();
                                    break;
                                default:
                                    ((ib9) za3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = ib9Var.T;
                }
                int topOffset = ((ib9Var.getLayoutParams().height - ((int) ib9Var.getTopOffset())) - ib9Var.getPaddingTop()) - ib9Var.getPaddingBottom();
                view2.setLayoutParams(new qe9(topOffset - ul.M(12.0f), topOffset));
                return new md9(view2);
        }
    }

    @Override // ie9
    public final void y(ef9 ef9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((ib9) this.e).d;
                int i = ef9Var.f;
                if ((i == 0 || i == 3) && (b = ef9Var.b()) >= 0 && b < arrayList.size()) {
                    ((gb9) ef9Var.a).f(((za9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
