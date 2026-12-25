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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yd3 extends oa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yd3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        switch (this.d) {
            case 0:
                vd3 vd3Var = (vd3) ((ae3) this.e).n3.get(vo9Var.b());
                int i = vd3Var.a;
                if (i != 5) {
                    if (i != 2 || vd3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = vo9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // zn9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((ae3) obj).n3.size();
            case 1:
                return ((ul6) obj).s.size();
            default:
                return ((bl9) obj).d.size();
        }
    }

    @Override // zn9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((vd3) ((ae3) obj).n3.get(i)).a;
            case 1:
                ArrayList arrayList = ((ul6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((ol6) arrayList.get(i)).a;
            default:
                return ((sk9) ((bl9) obj).d.get(i)).a;
        }
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                ae3 ae3Var = (ae3) obj;
                ArrayList arrayList = ae3Var.n3;
                int b2 = vo9Var.b();
                View view = vo9Var.a;
                vd3 vd3Var = (vd3) arrayList.get(b2);
                int i2 = vo9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((be3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((w3c) view).k(vd3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((tr5) view).setText(vd3Var.f);
                                    break;
                                }
                            } else {
                                ((m4c) view).setText(vd3Var.f);
                                break;
                            }
                        } else {
                            td3 td3Var = (td3) view;
                            int i3 = vd3Var.d;
                            int i4 = vd3Var.e;
                            int i5 = vd3Var.c;
                            CharSequence charSequence = vd3Var.f;
                            String str = vd3Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((vd3) arrayList.get(i6)).a == i2;
                            ImageView imageView = td3Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = d7c.I.o();
                                ni7 ni7Var = new ni7((byte) 1);
                                ni7Var.b(i3, i4);
                                ni7Var.b = o;
                                imageView.setBackground(ni7Var);
                                imageView.setImageResource(i5);
                            }
                            td3Var.b.setText(charSequence);
                            td3Var.d.setText(str);
                            td3Var.e = z;
                            td3Var.setWillNotDraw(!z);
                            int i7 = vd3Var.h;
                            if (i7 >= 0) {
                                zd3[] zd3VarArr = ae3Var.r3;
                                if (i7 >= zd3VarArr.length || zd3VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(ae3Var.t3[i7]);
                                }
                            }
                            ImageView imageView2 = td3Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(k93.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((ce3) view).a.setText(vd3Var.f);
                        break;
                    }
                } else {
                    a91 a91Var = (a91) view;
                    if (ae3Var.r3 != null) {
                        a91Var.e(ae3Var.u3, ae3Var.i3, ae3Var.s3);
                    }
                    ae3Var.i3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((ul6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    ol6 ol6Var = (ol6) arrayList2.get(i);
                    int i8 = vo9Var.f;
                    View view2 = vo9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        w3c w3cVar = (w3c) view2;
                                        if (ol6Var.f) {
                                            w3cVar.l(ol6Var.c, cq7.g1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((ol6) arrayList2.get(i9)).a != 2;
                                    tl6 tl6Var = (tl6) view2;
                                    Switch r2 = tl6Var.f;
                                    ImageView imageView3 = tl6Var.e;
                                    kp kpVar = tl6Var.d;
                                    ImageView imageView4 = tl6Var.a;
                                    ac acVar = tl6Var.c;
                                    int i10 = ol6Var.a;
                                    String str2 = ol6Var.c;
                                    int i11 = ol6Var.e;
                                    dl2 dl2Var = tl6Var.h;
                                    if (i10 == 3) {
                                        dl2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(ol6Var.d);
                                        acVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        tl6Var.w = z3;
                                        if (z3) {
                                            tl6Var.c(ol6Var, false);
                                            kpVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            kpVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        acVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(ml6.e(i11), false);
                                        tl6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        dl2Var.setVisibility(0);
                                        dl2Var.a(ml6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        kpVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        acVar.setText(str2);
                                        acVar.setTranslationX(cn.M(41.0f) * (uo6.a0 ? -2.2f : 1.0f));
                                        tl6Var.w = false;
                                        tl6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tl6Var.b.getLayoutParams();
                                    if (ol6Var.a == 3) {
                                        f = (uo6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = cn.M(f);
                                    tl6Var.n = z2;
                                    tl6Var.setWillNotDraw((z2 || tl6Var.r) ? false : true);
                                    tl6Var.b(ml6.f(), false);
                                    break;
                                }
                            } else {
                                m4c m4cVar = (m4c) view2;
                                String str3 = ol6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    m4cVar.setFixedSize(12);
                                } else {
                                    m4cVar.setFixedSize(0);
                                }
                                m4cVar.setText(str3);
                                m4cVar.setContentDescription(str3);
                                m4cVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((sl6) view2).a();
                            break;
                        }
                    } else {
                        ((tr5) view2).setText(ol6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = vo9Var.f;
                if (i12 == 0 || i12 == 3) {
                    zk9 zk9Var = (zk9) vo9Var.a;
                    zk9Var.setScaleX(1.0f);
                    zk9Var.setScaleY(1.0f);
                    zk9Var.d(i, ((sk9) ((bl9) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                ae3 ae3Var = (ae3) obj;
                z6c z6cVar = ae3Var.r2;
                if (i == 0) {
                    Context context = ae3Var.getContext();
                    int[] iArr = de3.s;
                    xd3 xd3Var = new xd3(this, context, iArr.length, iArr, de3.w);
                    ae3Var.y3 = xd3Var;
                    xd3Var.setInterceptTouch(false);
                    View view4 = ae3Var.y3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = ae3Var.getContext();
                    ce3 ce3Var = new ce3(context2);
                    TextView textView = new TextView(context2);
                    ce3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    f8c.X(textView, d7c.s6, null);
                    ce3Var.addView(textView, eff.d(-1, -2.0f, v28.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    ce3Var.setTag(-33024);
                    view = ce3Var;
                } else if (i == 3) {
                    view = new m4c(ae3Var.getContext());
                } else if (i == 4) {
                    View tr5Var = new tr5(ae3Var.getContext());
                    f8c.h(d7c.X5, z6cVar, tr5Var);
                    view = tr5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        be3 be3Var = new be3(ae3Var.getContext());
                        be3Var.a = new Path();
                        Paint paint = new Paint(1);
                        be3Var.b = paint;
                        be3Var.c = true;
                        paint.setShadowLayer(cn.M(1.0f), 0.0f, cn.M(-0.66f), 251658240);
                        paint.setColor(d7c.v0(null, d7c.X5, false));
                        view = be3Var;
                    } else if (i != 7) {
                        view = new td3(ae3Var.z3, ae3Var.getContext());
                    } else {
                        View la2Var = new la2(ae3Var.getContext(), b4);
                        int i2 = d7c.X5;
                        int i3 = ae3.A3;
                        f8c.h(i2, ae3Var.r2, la2Var);
                        view = la2Var;
                    }
                } else {
                    w3c w3cVar = new w3c(ae3Var.getContext());
                    f8c.W(w3cVar.getTextView(), d7c.j7, z6cVar);
                    f8c.h(d7c.X5, z6cVar, w3cVar);
                    view = w3cVar;
                }
                return new en9(view);
            case 1:
                ul6 ul6Var = (ul6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new tr5(context3);
                } else if (i == 1) {
                    view3 = new sl6(ul6Var, context3);
                } else if (i == 2) {
                    view3 = new nl6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new tl6(ul6Var, context3);
                } else if (i == 5) {
                    view3 = new w3c(23, null, context3, false, true);
                }
                return new en9(view3);
            default:
                bl9 bl9Var = (bl9) obj;
                if (i == 1) {
                    bl9Var.V = new FrameLayout(bl9Var.getContext());
                    f19 f19Var = new f19(0, null, bl9Var.getContext());
                    bl9Var.y0 = f19Var;
                    int v0 = d7c.v0(null, d7c.z8, false);
                    int i4 = d7c.b5;
                    f19Var.setColor(mr2.f(0.7f, v0, d7c.v0(null, i4, false)));
                    f8c.s(bl9Var.y0, i4, null, PorterDuff.Mode.MULTIPLY);
                    bl9Var.y0.setScaleX(0.0f);
                    bl9Var.y0.setScaleY(0.0f);
                    bl9Var.y0.setPadding(cn.M(1.0f), cn.M(1.0f), cn.M(1.0f), cn.M(1.0f));
                    bl9Var.V.addView(bl9Var.y0, eff.e(26, 26, 17));
                    bl9Var.y0.setOnClickListener(new View.OnClickListener(this) { // from class: rk9
                        public final /* synthetic */ yd3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            yd3 yd3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    bl9 bl9Var2 = (bl9) yd3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new a19(bl9Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((bl9) yd3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = bl9Var.V;
                } else if (i != 2) {
                    view2 = new zk9(bl9Var, bl9Var.getContext());
                } else {
                    bl9Var.W = new xfa(bl9Var, bl9Var.getContext());
                    ia3 ia3Var = new ia3(bl9Var, bl9Var.getContext());
                    bl9Var.z0 = ia3Var;
                    ia3Var.setImageResource(R.drawable.msg_reactions_expand);
                    bl9Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = bl9Var.Q0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        bl9Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        f8c.s(bl9Var.z0, d7c.b5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    ia3 ia3Var2 = bl9Var.z0;
                    int M = cn.M(28.0f);
                    int i5 = d7c.c6;
                    f8c.R(ia3Var2, d7c.g0(M, 0, mr2.p(d7c.v0(null, i5, false), 40)), null, f8c.g(i5, 40), null);
                    bl9Var.z0.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
                    bl9Var.z0.setContentDescription(uo6.M0(2131754879, null));
                    bl9Var.W.addView(bl9Var.z0, eff.e(30, 30, 17));
                    bl9Var.z0.setOnClickListener(new View.OnClickListener(this) { // from class: rk9
                        public final /* synthetic */ yd3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            yd3 yd3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    bl9 bl9Var2 = (bl9) yd3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new a19(bl9Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((bl9) yd3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = bl9Var.W;
                }
                int topOffset = ((bl9Var.getLayoutParams().height - ((int) bl9Var.getTopOffset())) - bl9Var.getPaddingTop()) - bl9Var.getPaddingBottom();
                view2.setLayoutParams(new ho9(topOffset - cn.M(12.0f), topOffset));
                return new en9(view2);
        }
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((bl9) this.e).d;
                int i = vo9Var.f;
                if ((i == 0 || i == 3) && (b = vo9Var.b()) >= 0 && b < arrayList.size()) {
                    ((zk9) vo9Var.a).f(((sk9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
