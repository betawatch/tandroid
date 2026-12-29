// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.time.YearMonth;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vs extends gh9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vs(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(pd2 pd2Var, int i, boolean z) {
        int v;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        ac7 ac7Var;
        if (pd2Var != null) {
            wd2 wd2Var = pd2Var.Vb;
            dc7 messageObject = pd2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    pd2Var.j3(true);
                    xu9 xu9Var = messageObject.z2;
                    ArrayList arrayList2 = xu9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) xu9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((ike) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((ike) arrayList2.get(size)).getY() + pd2Var.x0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.h1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (ac7Var = pd2Var.s3) == null) {
                        pd2Var.j3(true);
                        int i2 = pd2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        v = pd2Var.y1 ? y69.v(10.0f, pd2Var.Z1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        v = (int) pd2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = ac7Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            zb7 zb7Var = (zb7) arrayList.get(i3);
                            StaticLayout staticLayout = zb7Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = zb7Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = v + ((int) (zb7Var.s(arrayList, wd2Var) + zb7Var.f + zb7Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - zb7Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + zb7Var.s(arrayList, wd2Var) + v + zb7Var.f;
                                }
                                return (int) lineBottom;
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    @Override // gh9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((at) obj).i3.size();
            case 1:
                return ((md0) obj).i3.size() + 1;
            case 2:
                return ((ea1) obj).O;
            case 3:
            case 4:
                return 1;
            case 5:
                fc7 fc7Var = ((wc7) obj).r;
                if (fc7Var == null) {
                    return 0;
                }
                return fc7Var.f.size();
            default:
                return ((me8) obj).f.size();
        }
    }

    @Override // gh9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                if (i >= ((md0) obj).i3.size()) {
                    return 1L;
                }
                return ((ld0) r3.get(i)).a;
            case 2:
                ea1 ea1Var = (ea1) obj;
                return ((ea1Var.M - (i / 12)) * 100) + (ea1Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // gh9
    public final int d(int i) {
        switch (this.c) {
            case 1:
                return i >= ((md0) this.d).i3.size() ? 1 : 0;
            case 5:
                return 0;
            default:
                return super.d(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0374  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], ule, wme] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v13 */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        ?? r12;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        SparseArray sparseArray;
        BitmapDrawable bitmapDrawable;
        int i4;
        byte b = this.c;
        ?? r4 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                zs zsVar = (zs) ci9Var.a;
                f96 f96Var = (f96) ((at) obj).i3.get(i);
                int i5 = zs.h;
                ys ysVar = zsVar.c;
                int i6 = f96Var.b;
                int i7 = f96Var.d;
                ysVar.setImageResource(i6);
                TextView textView = zsVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!f96Var.e || t9f.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(fj6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(fj6.M0(i7, null)));
                    to2 to2Var = new to2(R.drawable.msg_mini_premiumlock, 0);
                    to2Var.n = 1;
                    to2Var.c(nm.M(13.0f));
                    spannableString.setSpan(to2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = nm.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                zsVar.b(duh.a(f96Var), false);
                int M = nm.M(18.0f);
                int i8 = yle.c6;
                ane.R(ysVar, yle.h0(M, M, M, M, 0, yle.v0(r12, i8, false), -16777216), r12, ane.M(i8), r12);
                ysVar.setForeground(f96Var.c);
                break;
            case 1:
                md0 md0Var = (md0) obj;
                qd0 qd0Var = md0Var.n3;
                ArrayList arrayList = md0Var.i3;
                nd0 nd0Var = (nd0) ci9Var.a;
                if (ci9Var.f != 0) {
                    nd0Var.d = true;
                    i2 = ((e) qd0Var).currentAccount;
                    boolean z3 = !t9f.h(i2).p();
                    if (nd0Var.w != z3) {
                        nd0Var.w = z3;
                        nd0Var.invalidate();
                    }
                    nd0Var.a = md0Var.m3;
                    z = md0Var.k3 == 1;
                    if (nd0Var.c != z) {
                        nd0Var.c = z;
                        nd0Var.invalidate();
                        break;
                    }
                } else {
                    nd0Var.d = false;
                    ld0 ld0Var = (ld0) arrayList.get(i);
                    if (ld0Var.b) {
                        i3 = ((e) qd0Var).currentAccount;
                        if (!t9f.h(i3).p()) {
                            z2 = true;
                            if (nd0Var.w != z2) {
                                nd0Var.w = z2;
                                nd0Var.invalidate();
                            }
                            nd0Var.a = ld0Var;
                            z = md0Var.k3 == ((ld0) arrayList.get(i)).a;
                            if (nd0Var.c == z) {
                                nd0Var.c = z;
                                nd0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (nd0Var.w != z2) {
                    }
                    nd0Var.a = ld0Var;
                    if (md0Var.k3 == ((ld0) arrayList.get(i)).a) {
                    }
                    if (nd0Var.c == z) {
                    }
                }
                break;
            case 2:
                ba1 ba1Var = (ba1) ci9Var.a;
                ea1 ea1Var = (ea1) obj;
                int i9 = ea1Var.M - (i / 12);
                int i10 = ea1Var.N - (i % 12);
                if (i10 < 0) {
                    i10 += 12;
                    i9--;
                }
                int i11 = ba1Var.b;
                SparseArray sparseArray2 = (SparseArray) ea1Var.W.get((i9 * 100) + i10);
                ea1 ea1Var2 = ba1Var.y;
                boolean z4 = (i9 == ba1Var.b && i10 == ba1Var.c) ? false : true;
                ba1Var.b = i9;
                ba1Var.c = i10;
                ba1Var.n = sparseArray2;
                if (z4 && ba1Var.r != null) {
                    for (int i12 = 0; i12 < ba1Var.r.size(); i12++) {
                        ((ImageReceiver) ba1Var.r.valueAt(i12)).J();
                        ((ImageReceiver) ba1Var.r.valueAt(i12)).n0(null);
                    }
                    ba1Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (ba1Var.r == null) {
                        ba1Var.r = new SparseArray();
                    }
                    int i13 = 0;
                    while (i13 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i13);
                        if (ba1Var.r.get(keyAt, r4) == null && ((ca1) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.n0(ba1Var);
                            dc7 dc7Var = ((ca1) sparseArray2.get(keyAt)).a;
                            if (dc7Var != null) {
                                boolean E2 = dc7Var.E2();
                                if (dc7.Z4(dc7Var.k)) {
                                    TLRPC.Document I0 = dc7Var.I0();
                                    TLRPC.PhotoSize y = pg4.y(I0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize y2 = pg4.y(I0.thumbs, ex7.q5, false, r4, false);
                                    if (y == y2) {
                                        y2 = r4;
                                    }
                                    if (y != null) {
                                        if (dc7Var.I1 != null) {
                                            imageReceiver.b0(au5.c(y2, I0), E2 ? "5_5_b" : "44_44", dc7Var.I1, null, dc7Var, 0);
                                        } else {
                                            imageReceiver.Z(au5.c(y2, I0), E2 ? "5_5_b" : "44_44", au5.c(y, I0), "b", null, dc7Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    TLRPC.MessageMedia messageMedia = dc7Var.k.media;
                                    if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !dc7Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize y3 = pg4.y(dc7Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize y4 = pg4.y(dc7Var.p0, ex7.q5, false, y3, false);
                                        if (!dc7Var.z0) {
                                            i4 = ((e) ea1Var2).currentAccount;
                                            if (!bu3.q(i4).d(dc7Var)) {
                                                BitmapDrawable bitmapDrawable2 = dc7Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.b0(null, null, bitmapDrawable2, null, dc7Var, 0);
                                                } else {
                                                    imageReceiver.Z(null, null, au5.f(y3, dc7Var.n0), "b", null, dc7Var, 0);
                                                }
                                            }
                                        }
                                        if (y4 == y3) {
                                            y3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = dc7Var.I1;
                                        TLObject tLObject = dc7Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            au5 f = au5.f(y4, tLObject);
                                            String str = E2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = dc7Var.I1;
                                            if (y4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = y4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.X(f, str, null, null, bitmapDrawable, r19, null, dc7Var, dc7.h6(dc7Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.X(au5.f(y4, tLObject), E2 ? "5_5_b" : "44_44", au5.f(y3, dc7Var.n0), "b", null, y4 != null ? y4.size : 0L, null, dc7Var, dc7.h6(dc7Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.o0(nm.M(22.0f));
                                ba1Var.r.put(keyAt, imageReceiver);
                                i13++;
                                sparseArray2 = sparseArray;
                                r4 = 0;
                            }
                        }
                        sparseArray = sparseArray2;
                        i13++;
                        sparseArray2 = sparseArray;
                        r4 = 0;
                    }
                }
                int i14 = i10 + 1;
                ba1Var.d = YearMonth.of(i9, i14).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i9, i10, 0);
                ba1Var.e = (calendar.get(7) + 6) % 7;
                ba1Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i15 = ba1Var.d + ba1Var.e;
                ba1Var.f = ((int) (i15 / 7.0f)) + (i15 % 7 == 0 ? 0 : 1);
                calendar.set(i9, i14, 0);
                ba1Var.a.l(fj6.e0(calendar.getTimeInMillis() / 1000, true), false);
                ea1Var2.J0(ba1Var, false);
                ba1Var.c(ea1Var.T, ea1Var.U);
                ba1Var.b(1.0f);
                ea1Var.J0(ba1Var, false);
                break;
            case 3:
            case 4:
                break;
            case 5:
                wc7 wc7Var = (wc7) obj;
                ov ovVar = wc7Var.f;
                int i16 = wc7Var.a;
                fc7 fc7Var = wc7Var.r;
                if (fc7Var != null && ci9Var.f == 0) {
                    pd2 pd2Var = (pd2) ci9Var.a;
                    pd2Var.setInvalidateSpoilersParent(fc7Var.i);
                    pd2Var.R3(ovVar.getMeasuredWidth(), ovVar.getMeasuredHeight());
                    int j1 = pd2Var.getMessageObject() != null ? pd2Var.getMessageObject().j1() : 0;
                    if (i16 == 2) {
                        wc7Var.g0.d.b((dc7) wc7Var.r.f.get(i));
                    }
                    dc7 dc7Var2 = (dc7) wc7Var.r.f.get(i);
                    fc7 fc7Var2 = wc7Var.r;
                    pd2Var.O3(dc7Var2, (xb7) fc7Var2.d.get(((dc7) fc7Var2.f.get(i)).h1()), true, true, false);
                    if (i16 == 1) {
                        pd2Var.setDelegate(new lo7());
                    }
                    if (wc7Var.r.f.size() > 1) {
                        pd2Var.B3(i16 == 1, false);
                        boolean z5 = j1 == ((dc7) wc7Var.r.f.get(i)).j1();
                        fc7 fc7Var3 = wc7Var.r;
                        boolean z6 = fc7Var3.g.get(((dc7) fc7Var3.f.get(i)).j1(), false);
                        pd2Var.D3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) ci9Var.a;
                me8 me8Var = (me8) obj;
                textView2.setText((CharSequence) me8Var.f.get(i));
                textView2.setTextColor(i == me8Var.d ? me8Var.I : me8Var.H);
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                zs zsVar = new zs(context);
                Paint paint = new Paint(1);
                zsVar.a = paint;
                Paint paint2 = new Paint(1);
                zsVar.b = paint2;
                zsVar.setOrientation(1);
                zsVar.setWillNotDraw(false);
                ys ysVar = new ys(context);
                zsVar.c = ysVar;
                ysVar.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
                zsVar.addView(ysVar, euh.r(58, 58, 1));
                TextView textView = new TextView(context);
                zsVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(yle.v0(null, yle.A6, false));
                zsVar.addView(textView, euh.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, nm.M(0.5f)));
                paint2.setColor(-1);
                return new mg9(zsVar);
            case 1:
                md0 md0Var = (md0) obj;
                return new mg9(new nd0(md0Var.n3, md0Var.getContext()));
            case 2:
                return new mg9(new ba1((ea1) obj, viewGroup.getContext()));
            case 3:
                return new mg9(((p72) obj).P);
            case 4:
                return new mg9(new ub((byte) 7, ((j92) obj).getContext(), this));
            case 5:
                Context context2 = viewGroup.getContext();
                wc7 wc7Var = (wc7) obj;
                cd7 cd7Var = wc7Var.g0;
                vc7 vc7Var = new vc7(this, context2, cd7Var.x, wc7Var.N, cd7Var.J);
                vc7Var.setClipChildren(false);
                vc7Var.setClipToPadding(false);
                vc7Var.setDelegate(new nk4(this));
                return new mg9(vc7Var);
            default:
                od6 od6Var = new od6(viewGroup.getContext(), null);
                od6Var.setGravity(17);
                od6Var.setTypeface(nm.o());
                od6Var.setTextSize(1, 14.0f);
                od6Var.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
                od6Var.setEllipsize(TextUtils.TruncateAt.END);
                od6Var.setSingleLine();
                od6Var.setMaxLines(1);
                od6Var.setLayoutParams(new oh9(-2, nm.M(28.0f)));
                u0i.b(od6Var, 0.075f, 1.4f);
                return new mg9(od6Var);
        }
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 5:
                wc7 wc7Var = (wc7) this.d;
                rc7 rc7Var = wc7Var.e;
                cd7 cd7Var = wc7Var.g0;
                if (wc7Var.r != null && (i = wc7Var.a) != 1) {
                    View view = ci9Var.a;
                    if (view instanceof pd2) {
                        pd2 pd2Var = (pd2) view;
                        if (i != 0) {
                            pd2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            xb7 c = wc7Var.c(pd2Var.getMessageObject());
                            pd2Var.setDrawSelectionBackground(c == null);
                            pd2Var.D3(true, c == null, false);
                            hc7 hc7Var = cd7Var.d;
                            if (!hc7Var.i && hc7Var.d != null && wc7Var.d(pd2Var)) {
                                dc7 messageObject = pd2Var.getMessageObject();
                                hc7 hc7Var2 = cd7Var.d;
                                pv1 pv1Var = hc7Var2.d;
                                if (pv1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = hc7Var2.e) < 0 || hc7Var2.f <= i2)) {
                                    String str = pv1Var.i;
                                    int[] f = str == null ? null : cv9.f(messageObject, str, pv1Var.o);
                                    hc7 hc7Var3 = cd7Var.d;
                                    if (f != null) {
                                        hc7Var3.e = f[0];
                                        hc7Var3.f = f[1];
                                    } else {
                                        hc7Var3.e = 0;
                                        hc7Var3.f = Math.min(mk7.w1(cd7Var.x).r4.f2.f(), pv1.d(messageObject));
                                    }
                                }
                            }
                            hc7 hc7Var4 = cd7Var.d;
                            if (!hc7Var4.i && hc7Var4.d != null && hc7Var4.e >= 0 && wc7Var.d(pd2Var) && !rc7Var.w()) {
                                hc7 hc7Var5 = cd7Var.d;
                                rc7Var.a0(pd2Var, hc7Var5.e, hc7Var5.f);
                                if (wc7Var.f0) {
                                    wc7Var.P = D(pd2Var, cd7Var.d.e, false);
                                    wc7Var.Q = D(pd2Var, cd7Var.d.f, true);
                                    wc7Var.R = true;
                                    wc7Var.f0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(ci9 ci9Var, int i) {
    }

    private final void F(ci9 ci9Var, int i) {
    }
}
