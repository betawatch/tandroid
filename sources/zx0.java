// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zx0 extends tb9 {
    public final /* synthetic */ byte c;
    public final Object d;

    public zx0(Context context) {
        this.c = (byte) 7;
        this.d = context;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
            case 4:
                return true;
            case 5:
                int i = zc9Var.f;
                return i == 0 || i == 2;
            case 6:
                return zc9Var.f == 1;
            case 7:
                int b = zc9Var.b();
                return b == 1 || b == 2 || b == 3 || b == 4 || b == 7;
            case 8:
                int i2 = zc9Var.f;
                return i2 == 1 || i2 == 2;
            case 9:
                return true;
            case 10:
                return false;
            case 11:
            default:
                return true;
        }
    }

    public final z77 E(int i) {
        v0a v0aVar = (v0a) this.d;
        int i2 = v0aVar.w;
        if (i >= i2 && i < v0aVar.x) {
            return (z77) v0aVar.e.get(i - i2);
        }
        int i3 = v0aVar.E;
        if (i < i3 || i >= v0aVar.F) {
            return null;
        }
        return (z77) v0aVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((xza) this.d).J2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // cc9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                return !((ig3) obj).X1.h() ? 3 : 1;
            case 2:
                return ((sa4) obj).d.size();
            case 3:
                return ((sj4) obj).f3.size();
            case 4:
                return ((j97) obj).c.size();
            case 5:
                return ((iu7) obj).h;
            case 6:
                return ((bq8) obj).W1;
            case 7:
                return 6;
            case 8:
                return ((v0a) obj).r;
            case 9:
                return ((k1a) obj).r.size();
            case 10:
                return ((xza) obj).J2.length;
            case 11:
                return ((s5c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override // cc9
    public final long c(int i) {
        gu7 gu7Var;
        switch (this.c) {
            case 5:
                iu7 iu7Var = (iu7) this.d;
                int i2 = iu7Var.E;
                if (i < i2 || i >= iu7Var.F) {
                    int i3 = iu7Var.n;
                    gu7Var = (i < i3 || i >= iu7Var.r) ? null : (gu7) iu7Var.a.get(i - i3);
                } else {
                    gu7Var = (gu7) iu7Var.b.get(i - i2);
                }
                if (gu7Var != null) {
                    return gu7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == iu7Var.y) {
                    return 2L;
                }
                if (i == iu7Var.s) {
                    return 3L;
                }
                if (i == iu7Var.w) {
                    return 4L;
                }
                if (i == iu7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // cc9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((qa4) ((sa4) obj).d.get(i)).a;
            case 3:
            case 4:
            default:
                return super.d(i);
            case 5:
                iu7 iu7Var = (iu7) obj;
                if (i < iu7Var.E || i >= iu7Var.F) {
                    if (i == 0 || i == iu7Var.y) {
                        return 1;
                    }
                    if (i == iu7Var.s) {
                        return 2;
                    }
                    if (i == iu7Var.w || i == iu7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 6:
                bq8 bq8Var = (bq8) obj;
                if (i != bq8Var.X1) {
                    if (i >= bq8Var.Y1 && i < bq8Var.Z1) {
                        return bq8Var.V0();
                    }
                    if (i >= bq8Var.a2 && i < bq8Var.b2) {
                        return 1;
                    }
                    if (i == bq8Var.c2) {
                        return 2;
                    }
                    if (i == bq8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == bq8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 7:
                if (i == 0 || i == 6) {
                    return 0;
                }
                if (i == 7) {
                    return 1;
                }
                return (i == 5 || i == 8) ? 3 : 2;
            case 8:
                v0a v0aVar = (v0a) obj;
                if (i == v0aVar.s || i == v0aVar.y) {
                    return 0;
                }
                z77 E = E(i);
                return (E == null || !E.I3()) ? 1 : 2;
        }
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        boolean z;
        i1a i1aVar;
        gu7 gu7Var = null;
        switch (this.c) {
            case 0:
            case 1:
                break;
            case 2:
                sa4 sa4Var = (sa4) this.d;
                ArrayList arrayList = sa4Var.d;
                if (((qa4) arrayList.get(i)).a == 1) {
                    ra4 ra4Var = (ra4) zc9Var.a;
                    ra4Var.c.setColorFilter(new PorterDuffColorFilter(sa4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    ra4Var.c.setImageDrawable(sa4Var.getContext().getDrawable(((qa4) arrayList.get(i)).b));
                    ra4Var.a.setText(((qa4) arrayList.get(i)).c);
                    ra4Var.b.setText(((qa4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((rj4) zc9Var).v.setData((qj4) ((sj4) this.d).f3.get(i));
                break;
            case 4:
                i97 i97Var = (i97) zc9Var.a;
                j97 j97Var = (j97) this.d;
                i97Var.a((TLObject) j97Var.c.get(i), ((Integer) j97Var.b.get(i)).intValue(), false);
                break;
            case 5:
                iu7 iu7Var = (iu7) this.d;
                atb atbVar = iu7Var.f;
                int i2 = zc9Var.f;
                View view = zc9Var.a;
                if (i2 == 0) {
                    hu7 hu7Var = (hu7) view;
                    int i3 = iu7Var.E;
                    if (i >= i3 && i < iu7Var.F) {
                        gu7Var = (gu7) iu7Var.b.get(i - i3);
                    }
                    int i4 = iu7Var.n;
                    if (i >= i4 && i < iu7Var.r) {
                        gu7Var = (gu7) iu7Var.a.get(i - i4);
                    }
                    if (gu7Var != null) {
                        boolean z2 = hu7Var.e == gu7Var;
                        boolean z3 = gu7Var == iu7Var.H;
                        boolean z4 = iu7Var.J.get(gu7Var.c) != null;
                        hu7Var.e = gu7Var;
                        hu7Var.a.setText(gu7Var.f);
                        hu7Var.d = i != iu7Var.F - 1;
                        hu7Var.b.a(z3, z2);
                        hu7Var.c.a(z4, z2);
                        break;
                    }
                } else if (i2 == 1) {
                    li5 li5Var = (li5) view;
                    if (i != 0) {
                        if (i == iu7Var.y) {
                            li5Var.setText(ue6.M0(2131743929, null));
                            break;
                        }
                    } else {
                        li5Var.setText(ue6.M0(2131743851, null));
                        break;
                    }
                } else if (i2 == 2) {
                    j33 j33Var = (j33) view;
                    Drawable drawable = j33Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = j33Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i5 = etb.N6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    cub.x(j33Var, drawable, i5, atbVar, mode);
                    cub.x(j33Var, drawable2, etb.k7, atbVar, mode);
                    co2 co2Var = new co2(drawable, drawable2);
                    j33Var.a.l(ue6.M0(2131743445, null), false);
                    j33Var.b.setImageDrawable(co2Var);
                    j33Var.c = false;
                    break;
                }
                break;
            case 6:
                View view2 = zc9Var.a;
                bq8 bq8Var = (bq8) this.d;
                int i6 = bq8Var.a2;
                if (i >= i6 && i < bq8Var.b2) {
                    ((pp8) view2).a((kq8) bq8Var.O1.get(i - i6), i != bq8Var.b2 - 1);
                    break;
                } else if (i >= bq8Var.Y1 && i < bq8Var.Z1) {
                    bq8Var.W0(view2);
                    break;
                }
                break;
            case 7:
                int i7 = zc9Var.f;
                if (i7 != 0) {
                    View view3 = zc9Var.a;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            ((nqb) view3).setText(i == 5 ? ue6.M0(2131745701, null) : ue6.M0(2131745704, null));
                            break;
                        } else {
                            vrb vrbVar = (vrb) view3;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        vrbVar.c(ue6.M0(2131745711, null), eu9.b0(lnd.g.a()), false, false);
                                        break;
                                    } else {
                                        vrbVar.c(ue6.M0(2131745703, null), nm9.k(new StringBuilder(), ((yt9) lnd.f.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = ue6.M0(2131745710, null);
                                    xt9 xt9Var = (xt9) lnd.e.a();
                                    vrbVar.c(M0, xt9Var == xt9.a ? ue6.M0(2131745709, null) : xt9Var == xt9.b ? ue6.M0(2131745707, null) : ue6.M0(2131745708, null), false, true);
                                    break;
                                }
                            } else {
                                vrbVar.c(ue6.M0(2131745700, null), nm9.k(new StringBuilder(), ((bu9) lnd.d.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        String M02 = ue6.M0(2131745705, null);
                        tm0 tm0Var = lnd.h;
                        tm0Var.a();
                        ((bqb) view3).f(M02, tm0Var.e, false);
                        break;
                    }
                } else {
                    ((li5) zc9Var.a).setText(i == 0 ? ue6.M0(2131745702, null) : ue6.M0(2131745706, null));
                    break;
                }
            case 8:
                v0a v0aVar = (v0a) this.d;
                ri4 ri4Var = v0aVar.K;
                int i8 = zc9Var.f;
                View view4 = zc9Var.a;
                if (i8 != 0) {
                    z77 E = E(i);
                    if (E != null) {
                        boolean z5 = v0aVar.J.j0() && i >= v0aVar.w && i < v0aVar.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                uja ujaVar = (uja) view4;
                                int e1 = ujaVar.getMessage() == null ? 0 : ujaVar.getMessage().e1();
                                ujaVar.f(E, true);
                                int e12 = ujaVar.getMessage().e1();
                                ri4Var.a = z77.B0(ujaVar.getMessage().k);
                                ri4Var.b = e12;
                                ujaVar.e(v0aVar.J.f(ri4Var), e1 == E.e1());
                                z = e1 == E.e1();
                                if (ujaVar.e0 != z5) {
                                    ujaVar.e0 = z5;
                                    if (!z) {
                                        ujaVar.f0 = z5 ? 1.0f : 0.0f;
                                    }
                                    ujaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            s0a s0aVar = (s0a) view4;
                            cub.h(etb.d6, null, s0aVar);
                            yja yjaVar = s0aVar.a;
                            int e13 = yjaVar.getMessage() == null ? 0 : yjaVar.getMessage().e1();
                            yjaVar.c(E, true);
                            int e14 = yjaVar.getMessage().e1();
                            ri4Var.a = z77.B0(yjaVar.getMessage().k);
                            ri4Var.b = e14;
                            yjaVar.b(v0aVar.J.f(ri4Var), e13 == E.e1());
                            z = e13 == E.e1();
                            if (yjaVar.P != z5) {
                                yjaVar.P = z5;
                                if (!z) {
                                    yjaVar.Q = z5 ? 1.0f : 0.0f;
                                }
                                yjaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    m85 m85Var = (m85) view4;
                    if (i != v0aVar.s) {
                        if (i == v0aVar.y) {
                            m85Var.b(ue6.M0(2131746076, null), ue6.M0(2131745210, null), new is8(this, (byte) 15));
                            break;
                        }
                    } else {
                        String M03 = ue6.M0(2131751301, null);
                        boolean equals = m85Var.getText().equals(M03);
                        boolean z6 = v0aVar.I;
                        if (!equals) {
                            m85Var.b(M03, z6 ? ue6.M0(2131747147, null) : ue6.M0(2131745767, null), new u0a(this));
                            break;
                        } else {
                            String M04 = z6 ? ue6.M0(2131747147, null) : ue6.M0(2131745767, null);
                            boolean z7 = v0aVar.I;
                            ri riVar = m85Var.b;
                            riVar.c(M04, true, z7);
                            riVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = zc9Var.a;
                k1a k1aVar = (k1a) this.d;
                ArrayList arrayList2 = k1aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    h1a h1aVar = (h1a) arrayList2.get(i);
                    j1a j1aVar = (j1a) view5;
                    o99 o99Var = j1aVar.d;
                    boolean z8 = o99Var == null || !o99Var.equals(h1aVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = h1aVar.a.g();
                        tL_reactionCount.count = h1aVar.b;
                        k1a k1aVar2 = j1aVar.s;
                        i1a i1aVar2 = new i1a(j1aVar, k1aVar2.a, j1aVar, tL_reactionCount, k1aVar2.c);
                        j1aVar.a = i1aVar2;
                        i1aVar2.E.d(gl.M(29.0f), gl.M(100.0f));
                        i1aVar = j1aVar.a;
                        i1aVar.p = true;
                        i1aVar.R = true;
                    } else {
                        i1aVar = j1aVar.a;
                        i1aVar.v = h1aVar.b;
                    }
                    j1aVar.d = h1aVar.a;
                    if (!z8) {
                        i1aVar.e = i1aVar.z;
                    }
                    i1aVar.z = gl.M(44.33f);
                    j1aVar.a.t = !TextUtils.isEmpty(h1aVar.c);
                    i1a i1aVar3 = j1aVar.a;
                    boolean z9 = i1aVar3.t;
                    gn gnVar = i1aVar3.F;
                    if (z9) {
                        gnVar.t(yw3.m(h1aVar.c, gnVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (gnVar != null) {
                        gnVar.t("", !z8, true);
                    }
                    j1aVar.a.getClass();
                    j1aVar.a.E.c(h1aVar.b, !z8);
                    i1a i1aVar4 = j1aVar.a;
                    if (i1aVar4.E != null && (i1aVar4.v > 0 || i1aVar4.t)) {
                        float f = i1aVar4.z;
                        float M = gl.M(j1aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r6.m));
                        i1a i1aVar5 = j1aVar.a;
                        i1aVar4.z = (int) (M + i1aVar5.F.d + f);
                        i1aVar4 = i1aVar5;
                    }
                    if (z8) {
                        i1aVar4.e = i1aVar4.z;
                    }
                    i1aVar4.A = gl.M(28.0f);
                    i1a i1aVar6 = j1aVar.a;
                    i1aVar6.o = j1aVar.e;
                    if (j1aVar.r) {
                        i1aVar6.a();
                    }
                    if (!z8) {
                        j1aVar.requestLayout();
                    }
                    ((j1a) view5).a(h1aVar.a.h == k1aVar.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((xza) this.d).J2;
                int length = (iArr.length - 1) - i;
                ay0 ay0Var = (ay0) zc9Var.a;
                int i9 = iArr[length];
                if (ay0Var.a != i9) {
                    ay0Var.a = i9;
                    ay0Var.requestLayout();
                    break;
                }
                break;
            case 11:
                q5c q5cVar = (q5c) zc9Var.a;
                p5c p5cVar = (p5c) ((s5c) this.d).U.get(i);
                s5c s5cVar = q5cVar.s;
                ne0 ne0Var = q5cVar.a;
                p5c p5cVar2 = q5cVar.e;
                z = p5cVar2 != null && p5cVar2.a == p5cVar.a && Objects.equals(p5cVar2.b, p5cVar.b);
                if (s5cVar.a0 >= 1.0f && s5cVar.k0 == null) {
                    q5cVar.setScaleX(1.0f);
                    q5cVar.setScaleY(1.0f);
                    q5cVar.setAlpha(1.0f);
                }
                q5cVar.e = p5cVar;
                if (!z) {
                    ne0Var.setAnimatedEmojiDrawable(null);
                    q5cVar.h = null;
                    q5cVar.n = 0;
                    if (p5cVar.a != 0) {
                        q5cVar.f = null;
                        ne0Var.setVisibility(0);
                        vl vlVar = new vl(3, s5cVar.a, p5cVar.a);
                        q5cVar.h = vlVar;
                        ne0Var.setAnimatedEmojiDrawable(vlVar);
                    } else {
                        q5cVar.f = ue6.M0(p5cVar.b.booleanValue() ? 2131743633 : 2131743632, null);
                        ne0Var.setVisibility(8);
                    }
                    q5cVar.setContentDescription(q5cVar.f);
                }
                q5cVar.a(z);
                q5cVar.requestLayout();
                q5cVar.invalidate();
                break;
            default:
                ((o1d) zc9Var.a).a = WallpapersListActivity.j0[i];
                break;
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        View view3;
        View view4;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        byte b = this.c;
        byte b2 = 5;
        final byte b3 = 1;
        final byte b4 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new eb9(((by0) obj).O1);
            case 1:
                ig3 ig3Var = (ig3) obj;
                if (i == 0) {
                    view = ig3Var.U1;
                } else if (i == 2) {
                    View view5 = ig3Var.V1;
                    lc9 lc9Var = new lc9(-1, -2);
                    int i2 = ig3Var.s0;
                    ((ViewGroup.MarginLayoutParams) lc9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) lc9Var).rightMargin = i2;
                    view5.setLayoutParams(lc9Var);
                    view = view5;
                } else {
                    nqb nqbVar = new nqb(viewGroup.getContext());
                    nqbVar.setFixedSize(12);
                    int i3 = etb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(etb.w0(null, i3, false));
                    cub.x(nqbVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    co2 co2Var = new co2(colorDrawable, etb.W0(viewGroup.getContext(), R.drawable.greydivider_bottom, etb.b7));
                    co2Var.x = true;
                    nqbVar.setBackgroundDrawable(co2Var);
                    view = nqbVar;
                }
                return new eb9(view);
            case 2:
                sa4 sa4Var = (sa4) obj;
                atb atbVar = sa4Var.a;
                if (i == 0) {
                    view2 = new pa4(sa4Var, sa4Var.getContext());
                } else if (i == 2) {
                    view2 = new yl4(sa4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = sa4Var.getContext();
                    ra4 ra4Var = new ra4(context);
                    ImageView imageView = new ImageView(context);
                    ra4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ra4Var.addView(imageView, vxe.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    ra4Var.a = textView;
                    textView.setTypeface(gl.o());
                    cub.X(textView, etb.G6, atbVar);
                    textView.setTextSize(1, 14.0f);
                    ra4Var.addView(textView, vxe.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    ra4Var.b = textView2;
                    cub.X(textView2, etb.y6, atbVar);
                    textView2.setTextSize(1, 14.0f);
                    ra4Var.addView(textView2, vxe.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = ra4Var;
                }
                return rw6.h(view2, view2, -1, -2);
            case 3:
                pj4 pj4Var = new pj4(viewGroup.getContext(), ((sj4) obj).o2);
                rj4 rj4Var = new rj4(pj4Var);
                rj4Var.v = pj4Var;
                pj4Var.setLayoutParams(new lc9(-2, gl.M(30.0f)));
                return rj4Var;
            case 4:
                i97 i97Var = new i97(viewGroup.getContext());
                i97Var.setLayoutParams(new lc9(-1, gl.M(50.0f)));
                return new eb9(i97Var);
            case 5:
                atb atbVar2 = ((iu7) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    hu7 hu7Var = new hu7(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    hu7Var.b = radioButton;
                    radioButton.setSize(gl.M(20.0f));
                    cub.O(radioButton, etb.g7, etb.h7, atbVar2);
                    boolean z = ue6.a0;
                    hu7Var.addView(radioButton, vxe.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    qh2 qh2Var = new qh2(24, atbVar2, context2);
                    hu7Var.c = qh2Var;
                    int i4 = etb.d6;
                    qh2Var.b(-1, i4, etb.k7);
                    qh2Var.setDrawUnchecked(false);
                    qh2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = ue6.a0;
                    hu7Var.addView(qh2Var, vxe.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    qh2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    hu7Var.a = textView3;
                    cub.X(textView3, etb.G6, atbVar2);
                    zo8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((ue6.a0 ? 5 : 3) | 16);
                    boolean z3 = ue6.a0;
                    hu7Var.addView(textView3, vxe.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    cub.h(i4, atbVar2, hu7Var);
                    view3 = hu7Var;
                } else if (i == 2) {
                    j33 j33Var = new j33(70, atbVar2, context2);
                    j33Var.d = (byte) 61;
                    cub.h(etb.d6, atbVar2, j33Var);
                    view3 = j33Var;
                } else if (i != 3) {
                    li5 li5Var = new li5(context2, atbVar2);
                    cub.h(etb.d6, atbVar2, li5Var);
                    view3 = li5Var;
                } else {
                    view3 = new pha(context2, (nm9) null);
                }
                return rw6.h(view3, view3, -1, -2);
            case 6:
                Context context3 = viewGroup.getContext();
                bq8 bq8Var = (bq8) obj;
                View X0 = bq8Var.X0(context3, i);
                if (X0 != null) {
                    return rw6.h(X0, X0, -1, -2);
                }
                if (i == 0) {
                    stb stbVar = new stb((byte) 10, context3, this);
                    bq8Var.j2 = stbVar;
                    stbVar.setOrientation(1);
                    View view6 = bq8Var.s2;
                    if (view6 == null) {
                        bq8Var.i2 = new oa4(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = etb.Dk;
                        canvas.drawColor(yn2.f(0.5f, etb.v0(i5, bq8Var.H0), etb.v0(etb.h5, bq8Var.H0)));
                        bq8Var.i2.setBackgroundBitmap(createBitmap);
                        wu4 wu4Var = bq8Var.i2.b;
                        wu4Var.z = i5;
                        wu4Var.A = etb.Ck;
                        wu4Var.b();
                        stbVar.addView(bq8Var.i2, vxe.r(or7.p2, or7.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) bq8Var.s2.getParent()).removeView(bq8Var.s2);
                        }
                        bq8Var.U0(stbVar);
                    }
                    if (bq8Var.E2 == null) {
                        FrameLayout frameLayout3 = new FrameLayout(context3);
                        bq8Var.E2 = frameLayout3;
                        frameLayout3.setClipChildren(false);
                        Integer num = bq8Var.l2;
                        new PorterDuffColorFilter(num == null ? etb.v0(etb.v6, bq8Var.H0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        bq8Var.F2 = new t96[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            bq8Var.F2[i6] = new n21(context3, bq8Var.H0, (byte) 5);
                            bq8Var.F2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            bq8Var.F2[i6].setTextSize(1, 16.0f);
                            bq8Var.F2[i6].setTypeface(gl.o());
                            bq8Var.F2[i6].setGravity(1);
                            cub.X(bq8Var.F2[i6], etb.G6, bq8Var.H0);
                            cub.G(bq8Var.F2[i6], etb.J6, bq8Var.H0);
                            bq8Var.E2.addView(bq8Var.F2[i6], vxe.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (bq8Var.E2.getParent() != null) {
                        ((ViewGroup) bq8Var.E2.getParent()).removeView(bq8Var.E2);
                    }
                    stbVar.addView(bq8Var.E2, vxe.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (bq8Var.G2 == null) {
                        t96 t96Var = new t96(bq8Var.getContext(), bq8Var.H0);
                        bq8Var.G2 = t96Var;
                        t96Var.setTextSize(1, 14.0f);
                        bq8Var.G2.setGravity(1);
                        cub.X(bq8Var.G2, etb.G6, bq8Var.H0);
                        cub.G(bq8Var.G2, etb.J6, bq8Var.H0);
                    }
                    if (bq8Var.G2.getParent() != null) {
                        ((ViewGroup) bq8Var.G2.getParent()).removeView(bq8Var.G2);
                    }
                    stbVar.addView(bq8Var.G2, vxe.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    bq8Var.Z0(false);
                    bq8Var.h2 = new ub(context3, b2);
                    f56 f56Var = new f56((byte) 14, context3, this);
                    f56Var.setClipChildren(false);
                    f56Var.addView(bq8Var.h2);
                    f56Var.addView(stbVar);
                    oa4 oa4Var = bq8Var.i2;
                    view4 = f56Var;
                    if (oa4Var != null) {
                        oa4Var.setStarParticlesView(bq8Var.h2);
                        view4 = f56Var;
                    }
                } else if (i == 2) {
                    int i7 = etb.a7;
                    pha phaVar = new pha(context3, etb.v0(i7, bq8Var.H0), 0);
                    cub.h(i7, bq8Var.H0, phaVar);
                    view4 = phaVar;
                } else if (i == 3) {
                    view4 = new u72(context3, r6);
                } else if (i == 4) {
                    view4 = new u1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new aq8(this, context3, bq8Var.H0);
                } else {
                    mqb mqbVar = new mqb(context3, bq8Var.H0);
                    mqbVar.setBackground(true);
                    String M0 = ue6.M0(2131749443, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = etb.Xc;
                    mqbVar.setText(gl.H2(gl.O2(M0, i8, 0, new Runnable(this) { // from class: zp8
                        public final /* synthetic */ zx0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            zx0 zx0Var = this.b;
                            switch (b5) {
                                case 0:
                                    y01.u(((bq8) zx0Var.d).k2.getParentActivity(), ue6.M0(2131743836, null));
                                    break;
                                default:
                                    y01.u(((bq8) zx0Var.d).k2.getParentActivity(), ue6.M0(2131746497, null));
                                    break;
                            }
                        }
                    }, null), gl.O2(ue6.M0(2131749444, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: zp8
                        public final /* synthetic */ zx0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b3;
                            zx0 zx0Var = this.b;
                            switch (b5) {
                                case 0:
                                    y01.u(((bq8) zx0Var.d).k2.getParentActivity(), ue6.M0(2131743836, null));
                                    break;
                                default:
                                    y01.u(((bq8) zx0Var.d).k2.getParentActivity(), ue6.M0(2131746497, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = mqbVar;
                }
                view4.setLayoutParams(new lc9(-1, -2));
                bq8Var.T0(i, view4);
                return new eb9(view4);
            case 7:
                Context context4 = (Context) obj;
                if (i == 0) {
                    frameLayout = new li5(context4);
                } else if (i == 1) {
                    frameLayout = new bqb(context4);
                } else if (i == 2) {
                    vrb vrbVar = new vrb(context4);
                    vrbVar.setCanDisable(true);
                    frameLayout = vrbVar;
                } else {
                    frameLayout = new nqb(context4);
                }
                frameLayout.setLayoutParams(new lc9(-1, -2));
                return new eb9(frameLayout);
            case 8:
                if (i == 0) {
                    frameLayout2 = new m85(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    s0a s0aVar = new s0a(context5);
                    yja yjaVar = new yja(2, null, context5);
                    s0aVar.a = yjaVar;
                    yjaVar.r.setVisibility(8);
                    s0aVar.addView(yjaVar);
                    frameLayout2 = s0aVar;
                } else {
                    frameLayout2 = new t0a(viewGroup.getContext());
                }
                frameLayout2.setLayoutParams(new lc9(-1, -2));
                return new eb9(frameLayout2);
            case 9:
                k1a k1aVar = (k1a) obj;
                return new eb9(new j1a(k1aVar, k1aVar.getContext()));
            case 10:
                ay0 ay0Var = new ay0(((xza) obj).getContext());
                ay0Var.a = 0;
                return new eb9(ay0Var);
            case 11:
                q5c q5cVar = new q5c((s5c) obj, viewGroup.getContext());
                q5cVar.setLayoutParams(new lc9(-2, -1));
                return new eb9(q5cVar);
            default:
                t1d t1dVar = (t1d) obj;
                return new eb9(new o1d(t1dVar.F, t1dVar.c));
        }
    }

    @Override // cc9
    public final void y(zc9 zc9Var) {
        switch (this.c) {
            case 9:
                k1a k1aVar = (k1a) this.d;
                ArrayList arrayList = k1aVar.r;
                int b = zc9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((j1a) zc9Var.a).a(((h1a) arrayList.get(b)).a.h == k1aVar.h, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ zx0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(zc9 zc9Var, int i) {
    }

    private final void G(zc9 zc9Var, int i) {
    }
}
