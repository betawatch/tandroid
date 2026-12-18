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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wc3 extends oa {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wc3(Object obj, byte b) {
        this.d = b;
        this.e = obj;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        switch (this.d) {
            case 0:
                tc3 tc3Var = (tc3) ((yc3) this.e).o3.get(co9Var.b());
                int i = tc3Var.a;
                if (i != 5) {
                    if (i != 2 || tc3Var.h == -1) {
                        break;
                    }
                }
                break;
            case 1:
                int i2 = co9Var.f;
                if (i2 != 4 && i2 != 3 && i2 != 5) {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // gn9
    public final int b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((yc3) obj).o3.size();
            case 1:
                return ((nk6) obj).s.size();
            default:
                return ((hk9) obj).d.size();
        }
    }

    @Override // gn9
    public final int d(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((tc3) ((yc3) obj).o3.get(i)).a;
            case 1:
                ArrayList arrayList = ((nk6) obj).s;
                if (i < 0 || i >= arrayList.size()) {
                    return 2;
                }
                return ((hk6) arrayList.get(i)).a;
            default:
                return ((yj9) ((hk9) obj).d.get(i)).a;
        }
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        float f;
        byte b = this.d;
        Boolean bool = null;
        Object obj = this.e;
        switch (b) {
            case 0:
                yc3 yc3Var = (yc3) obj;
                ArrayList arrayList = yc3Var.o3;
                int b2 = co9Var.b();
                View view = co9Var.a;
                tc3 tc3Var = (tc3) arrayList.get(b2);
                int i2 = co9Var.f;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                if (i2 != 4) {
                                    if (i2 != 5) {
                                        if (i2 == 6) {
                                            ((zc3) view).setTop(true);
                                            break;
                                        }
                                    } else {
                                        ((b3c) view).k(tc3Var.f.toString(), false);
                                        break;
                                    }
                                } else {
                                    ((qq5) view).setText(tc3Var.f);
                                    break;
                                }
                            } else {
                                ((r3c) view).setText(tc3Var.f);
                                break;
                            }
                        } else {
                            rc3 rc3Var = (rc3) view;
                            int i3 = tc3Var.d;
                            int i4 = tc3Var.e;
                            int i5 = tc3Var.c;
                            CharSequence charSequence = tc3Var.f;
                            String str = tc3Var.g;
                            int i6 = i + 1;
                            boolean z = i6 < b() && ((tc3) arrayList.get(i6)).a == i2;
                            ImageView imageView = rc3Var.a;
                            if (i5 == 0) {
                                imageView.setVisibility(8);
                            } else {
                                imageView.setVisibility(0);
                                boolean o = j6c.I.o();
                                qh7 qh7Var = new qh7((byte) 1);
                                qh7Var.b(i3, i4);
                                qh7Var.b = o;
                                imageView.setBackground(qh7Var);
                                imageView.setImageResource(i5);
                            }
                            rc3Var.b.setText(charSequence);
                            rc3Var.d.setText(str);
                            rc3Var.e = z;
                            rc3Var.setWillNotDraw(!z);
                            int i7 = tc3Var.h;
                            if (i7 >= 0) {
                                xc3[] xc3VarArr = yc3Var.s3;
                                if (i7 >= xc3VarArr.length || xc3VarArr[i7].c > 0) {
                                    bool = Boolean.valueOf(yc3Var.u3[i7]);
                                }
                            }
                            ImageView imageView2 = rc3Var.c;
                            if (bool != null) {
                                imageView2.setVisibility(0);
                                imageView2.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(360L).setInterpolator(i83.h).start();
                                break;
                            } else {
                                imageView2.setVisibility(8);
                                break;
                            }
                        }
                    } else {
                        ((ad3) view).a.setText(tc3Var.f);
                        break;
                    }
                } else {
                    c81 c81Var = (c81) view;
                    if (yc3Var.s3 != null) {
                        c81Var.e(yc3Var.v3, yc3Var.j3, yc3Var.t3);
                    }
                    yc3Var.j3 = false;
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = ((nk6) obj).s;
                if (i >= 0 && i < arrayList2.size()) {
                    hk6 hk6Var = (hk6) arrayList2.get(i);
                    int i8 = co9Var.f;
                    View view2 = co9Var.a;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                if (i8 != 3 && i8 != 4) {
                                    if (i8 == 5) {
                                        b3c b3cVar = (b3c) view2;
                                        if (hk6Var.f) {
                                            b3cVar.l(hk6Var.c, ep7.e1().getBoolean("view_animations", true), false);
                                            break;
                                        }
                                    }
                                } else {
                                    int i9 = i + 1;
                                    boolean z2 = i9 < arrayList2.size() && ((hk6) arrayList2.get(i9)).a != 2;
                                    mk6 mk6Var = (mk6) view2;
                                    Switch r2 = mk6Var.f;
                                    ImageView imageView3 = mk6Var.e;
                                    ko koVar = mk6Var.d;
                                    ImageView imageView4 = mk6Var.a;
                                    ac acVar = mk6Var.c;
                                    int i10 = hk6Var.a;
                                    String str2 = hk6Var.c;
                                    int i11 = hk6Var.e;
                                    ck2 ck2Var = mk6Var.h;
                                    if (i10 == 3) {
                                        ck2Var.setVisibility(8);
                                        imageView4.setVisibility(0);
                                        imageView4.setImageResource(hk6Var.d);
                                        acVar.setText(str2);
                                        boolean z3 = Integer.bitCount(i11) > 1;
                                        mk6Var.w = z3;
                                        if (z3) {
                                            mk6Var.c(hk6Var, false);
                                            koVar.setVisibility(0);
                                            imageView3.setVisibility(0);
                                        } else {
                                            koVar.setVisibility(8);
                                            imageView3.setVisibility(8);
                                        }
                                        acVar.setTranslationX(0.0f);
                                        r2.setVisibility(0);
                                        r2.c(fk6.e(i11), false);
                                        mk6Var.r = Integer.bitCount(i11) > 1;
                                    } else {
                                        ck2Var.setVisibility(0);
                                        ck2Var.a(fk6.e(i11), false);
                                        imageView4.setVisibility(8);
                                        r2.setVisibility(8);
                                        koVar.setVisibility(8);
                                        imageView3.setVisibility(8);
                                        acVar.setText(str2);
                                        acVar.setTranslationX(cm.M(41.0f) * (on6.a0 ? -2.2f : 1.0f));
                                        mk6Var.w = false;
                                        mk6Var.r = false;
                                    }
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mk6Var.b.getLayoutParams();
                                    if (hk6Var.a == 3) {
                                        f = (on6.a0 ? 64 : 75) + 4;
                                    } else {
                                        f = 8.0f;
                                    }
                                    marginLayoutParams.rightMargin = cm.M(f);
                                    mk6Var.n = z2;
                                    mk6Var.setWillNotDraw((z2 || mk6Var.r) ? false : true);
                                    mk6Var.b(fk6.f(), false);
                                    break;
                                }
                            } else {
                                r3c r3cVar = (r3c) view2;
                                String str3 = hk6Var.c;
                                if (TextUtils.isEmpty(str3)) {
                                    r3cVar.setFixedSize(12);
                                } else {
                                    r3cVar.setFixedSize(0);
                                }
                                r3cVar.setText(str3);
                                r3cVar.setContentDescription(str3);
                                r3cVar.setBackground(null);
                                break;
                            }
                        } else {
                            ((lk6) view2).a();
                            break;
                        }
                    } else {
                        ((qq5) view2).setText(hk6Var.c);
                        break;
                    }
                }
                break;
            default:
                int i12 = co9Var.f;
                if (i12 == 0 || i12 == 3) {
                    fk9 fk9Var = (fk9) co9Var.a;
                    fk9Var.setScaleX(1.0f);
                    fk9Var.setScaleY(1.0f);
                    fk9Var.d(i, ((yj9) ((hk9) obj).d.get(i)).c);
                    break;
                }
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        byte b = this.d;
        Object obj = this.e;
        View view3 = null;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                yc3 yc3Var = (yc3) obj;
                f6c f6cVar = yc3Var.r2;
                if (i == 0) {
                    Context context = yc3Var.getContext();
                    int[] iArr = bd3.s;
                    vc3 vc3Var = new vc3(this, context, iArr.length, iArr, bd3.w);
                    yc3Var.z3 = vc3Var;
                    vc3Var.setInterceptTouch(false);
                    View view4 = yc3Var.z3;
                    view4.setTag(-33024);
                    view = view4;
                } else if (i == 1) {
                    Context context2 = yc3Var.getContext();
                    ad3 ad3Var = new ad3(context2);
                    TextView textView = new TextView(context2);
                    ad3Var.a = textView;
                    textView.setGravity(17);
                    textView.setTextSize(1, 13.0f);
                    m7c.X(textView, j6c.s6, null);
                    ad3Var.addView(textView, zdf.d(-1, -2.0f, v18.D1, 24.0f, 0.0f, 24.0f, 14.0f));
                    ad3Var.setTag(-33024);
                    view = ad3Var;
                } else if (i == 3) {
                    view = new r3c(yc3Var.getContext());
                } else if (i == 4) {
                    View qq5Var = new qq5(yc3Var.getContext());
                    m7c.h(j6c.X5, f6cVar, qq5Var);
                    view = qq5Var;
                } else if (i != 5) {
                    byte b4 = 6;
                    if (i == 6) {
                        zc3 zc3Var = new zc3(yc3Var.getContext());
                        zc3Var.a = new Path();
                        Paint paint = new Paint(1);
                        zc3Var.b = paint;
                        zc3Var.c = true;
                        paint.setShadowLayer(cm.M(1.0f), 0.0f, cm.M(-0.66f), 251658240);
                        paint.setColor(j6c.v0(null, j6c.X5, false));
                        view = zc3Var;
                    } else if (i != 7) {
                        view = new rc3(yc3Var.A3, yc3Var.getContext());
                    } else {
                        View q92Var = new q92(yc3Var.getContext(), b4);
                        int i2 = j6c.X5;
                        int i3 = yc3.B3;
                        m7c.h(i2, yc3Var.r2, q92Var);
                        view = q92Var;
                    }
                } else {
                    b3c b3cVar = new b3c(yc3Var.getContext());
                    m7c.W(b3cVar.getTextView(), j6c.j7, f6cVar);
                    m7c.h(j6c.X5, f6cVar, b3cVar);
                    view = b3cVar;
                }
                return new lm9(view);
            case 1:
                nk6 nk6Var = (nk6) obj;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    view3 = new qq5(context3);
                } else if (i == 1) {
                    view3 = new lk6(nk6Var, context3);
                } else if (i == 2) {
                    view3 = new gk6(context3);
                } else if (i == 3 || i == 4) {
                    view3 = new mk6(nk6Var, context3);
                } else if (i == 5) {
                    view3 = new b3c(23, null, context3, false, true);
                }
                return new lm9(view3);
            default:
                hk9 hk9Var = (hk9) obj;
                if (i == 1) {
                    hk9Var.V = new FrameLayout(hk9Var.getContext());
                    r09 r09Var = new r09(0, null, hk9Var.getContext());
                    hk9Var.y0 = r09Var;
                    int v0 = j6c.v0(null, j6c.z8, false);
                    int i4 = j6c.b5;
                    r09Var.setColor(lq2.f(0.7f, v0, j6c.v0(null, i4, false)));
                    m7c.s(hk9Var.y0, i4, null, PorterDuff.Mode.MULTIPLY);
                    hk9Var.y0.setScaleX(0.0f);
                    hk9Var.y0.setScaleY(0.0f);
                    hk9Var.y0.setPadding(cm.M(1.0f), cm.M(1.0f), cm.M(1.0f), cm.M(1.0f));
                    hk9Var.V.addView(hk9Var.y0, zdf.e(26, 26, 17));
                    hk9Var.y0.setOnClickListener(new View.OnClickListener(this) { // from class: xj9
                        public final /* synthetic */ wc3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b5 = b2;
                            wc3 wc3Var = this.b;
                            switch (b5) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    hk9 hk9Var2 = (hk9) wc3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new m09(hk9Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((hk9) wc3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = hk9Var.V;
                } else if (i != 2) {
                    view2 = new fk9(hk9Var, hk9Var.getContext());
                } else {
                    hk9Var.W = new gfa(hk9Var, hk9Var.getContext());
                    g93 g93Var = new g93(hk9Var, hk9Var.getContext());
                    hk9Var.z0 = g93Var;
                    g93Var.setImageResource(R.drawable.msg_reactions_expand);
                    hk9Var.z0.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    byte b5 = hk9Var.Q0;
                    if (b5 == 1 || b5 == 2 || b5 == 4) {
                        hk9Var.z0.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
                    } else {
                        m7c.s(hk9Var.z0, j6c.b5, null, PorterDuff.Mode.MULTIPLY);
                    }
                    g93 g93Var2 = hk9Var.z0;
                    int M = cm.M(28.0f);
                    int i5 = j6c.c6;
                    m7c.R(g93Var2, j6c.f0(M, 0, lq2.o(j6c.v0(null, i5, false), 40)), null, m7c.g(i5, 40), null);
                    hk9Var.z0.setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(2.0f));
                    hk9Var.z0.setContentDescription(on6.M0(2131754879, null));
                    hk9Var.W.addView(hk9Var.z0, zdf.e(30, 30, 17));
                    hk9Var.z0.setOnClickListener(new View.OnClickListener(this) { // from class: xj9
                        public final /* synthetic */ wc3 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view5) {
                            byte b52 = b3;
                            wc3 wc3Var = this.b;
                            switch (b52) {
                                case 0:
                                    view5.getLocationOnScreen(new int[2]);
                                    hk9 hk9Var2 = (hk9) wc3Var.e;
                                    view5.getMeasuredWidth();
                                    view5.getMeasuredHeight();
                                    new m09(hk9Var2.x0, 4, true).show();
                                    break;
                                default:
                                    ((hk9) wc3Var.e).o();
                                    break;
                            }
                        }
                    });
                    view2 = hk9Var.W;
                }
                int topOffset = ((hk9Var.getLayoutParams().height - ((int) hk9Var.getTopOffset())) - hk9Var.getPaddingTop()) - hk9Var.getPaddingBottom();
                view2.setLayoutParams(new on9(topOffset - cm.M(12.0f), topOffset));
                return new lm9(view2);
        }
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        int b;
        switch (this.d) {
            case 2:
                ArrayList arrayList = ((hk9) this.e).d;
                int i = co9Var.f;
                if ((i == 0 || i == 3) && (b = co9Var.b()) >= 0 && b < arrayList.size()) {
                    ((fk9) co9Var.a).f(((yj9) arrayList.get(b)).c, false);
                    break;
                }
                break;
        }
    }
}
