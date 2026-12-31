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
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xs extends vb9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xs(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(hc2 hc2Var, int i, boolean z) {
        int v;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        x77 x77Var;
        if (hc2Var != null) {
            nc2 nc2Var = hc2Var.Vb;
            z77 messageObject = hc2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    hc2Var.j3(true);
                    fp9 fp9Var = messageObject.z2;
                    ArrayList arrayList2 = fp9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) fp9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((kte) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((kte) arrayList2.get(size)).getY() + hc2Var.x0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.h1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (x77Var = hc2Var.s3) == null) {
                        hc2Var.j3(true);
                        int i2 = hc2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        v = hc2Var.y1 ? dd8.v(10.0f, hc2Var.Z1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        v = (int) hc2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = x77Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            w77 w77Var = (w77) arrayList.get(i3);
                            StaticLayout staticLayout = w77Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = w77Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = v + ((int) (w77Var.t(arrayList, nc2Var) + w77Var.f + w77Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - w77Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + w77Var.t(arrayList, nc2Var) + v + w77Var.f;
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

    @Override // vb9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ct) obj).i3.size();
            case 1:
                jkc jkcVar = ((uv) obj).s;
                if (jkcVar != null) {
                    return jkcVar.items.size();
                }
                return 0;
            case 2:
                return ((hd0) obj).i3.size() + 1;
            case 3:
                return ((q91) obj).O;
            case 4:
            case 5:
                return 1;
            case 6:
                b87 b87Var = ((s87) obj).r;
                if (b87Var != null) {
                    return b87Var.f.size();
                }
                return 0;
            default:
                return ((v98) obj).f.size();
        }
    }

    @Override // vb9
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 2:
                if (i >= ((hd0) obj).i3.size()) {
                    return 1L;
                }
                return ((gd0) r3.get(i)).a;
            case 3:
                q91 q91Var = (q91) obj;
                return ((q91Var.M - (i / 12)) * 100) + (q91Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // vb9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList<wjc> arrayList = ((uv) obj).s.items;
                return !(arrayList.get((arrayList.size() - i) - 1) instanceof jlc) ? 1 : 0;
            case 2:
                return i < ((hd0) obj).i3.size() ? 0 : 1;
            case 6:
                return 0;
            default:
                return super.d(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0376  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean[], wue, xve] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v15, types: [android.view.View, java.lang.Object, org.telegram.tgnet.TLRPC$PhotoSize] */
    /* JADX WARN: Type inference failed for: r4v16 */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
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
                bt btVar = (bt) rc9Var.a;
                u56 u56Var = (u56) ((ct) obj).i3.get(i);
                int i5 = bt.h;
                at atVar = btVar.c;
                int i6 = u56Var.b;
                int i7 = u56Var.d;
                atVar.setImageResource(i6);
                TextView textView = btVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!u56Var.e || zhf.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(rf6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(rf6.M0(i7, null)));
                    fn2 fn2Var = new fn2(R.drawable.msg_mini_premiumlock, 0);
                    fn2Var.n = 1;
                    fn2Var.c(pm.M(13.0f));
                    spannableString.setSpan(fn2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = pm.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                btVar.b(f2i.a(u56Var), false);
                int M = pm.M(18.0f);
                int i8 = ave.c6;
                bwe.R(atVar, ave.h0(M, M, M, M, 0, ave.v0(r12, i8, false), -16777216), r12, bwe.M(i8), r12);
                atVar.setForeground(u56Var.c);
                break;
            case 1:
                uv uvVar = (uv) obj;
                tv tvVar = uvVar.w;
                wjc wjcVar = uvVar.s.items.get((r4.size() - i) - 1);
                int i9 = rc9Var.f;
                View view = rc9Var.a;
                if (i9 != 0) {
                    cx cxVar = (cx) view;
                    cxVar.a0 = (r77) tvVar.b.get(wjcVar);
                    wlc wlcVar = (wlc) wjcVar;
                    cxVar.b(wlcVar, (dx) uvVar.y.H.f(wlcVar.video_id), false, true);
                    break;
                } else {
                    kw kwVar = (kw) view;
                    kwVar.V = (r77) tvVar.b.get(wjcVar);
                    kwVar.a((jlc) wjcVar, uvVar.x.I.cached_page, false, true);
                    break;
                }
            case 2:
                hd0 hd0Var = (hd0) obj;
                ld0 ld0Var = hd0Var.n3;
                ArrayList arrayList = hd0Var.i3;
                id0 id0Var = (id0) rc9Var.a;
                if (rc9Var.f != 0) {
                    id0Var.d = true;
                    i2 = ((e) ld0Var).currentAccount;
                    boolean z3 = !zhf.h(i2).p();
                    if (id0Var.w != z3) {
                        id0Var.w = z3;
                        id0Var.invalidate();
                    }
                    id0Var.a = hd0Var.m3;
                    z = hd0Var.k3 == 1;
                    if (id0Var.c != z) {
                        id0Var.c = z;
                        id0Var.invalidate();
                        break;
                    }
                } else {
                    id0Var.d = false;
                    gd0 gd0Var = (gd0) arrayList.get(i);
                    if (gd0Var.b) {
                        i3 = ((e) ld0Var).currentAccount;
                        if (!zhf.h(i3).p()) {
                            z2 = true;
                            if (id0Var.w != z2) {
                                id0Var.w = z2;
                                id0Var.invalidate();
                            }
                            id0Var.a = gd0Var;
                            z = hd0Var.k3 == ((gd0) arrayList.get(i)).a;
                            if (id0Var.c == z) {
                                id0Var.c = z;
                                id0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (id0Var.w != z2) {
                    }
                    id0Var.a = gd0Var;
                    if (hd0Var.k3 == ((gd0) arrayList.get(i)).a) {
                    }
                    if (id0Var.c == z) {
                    }
                }
                break;
            case 3:
                n91 n91Var = (n91) rc9Var.a;
                q91 q91Var = (q91) obj;
                int i10 = q91Var.M - (i / 12);
                int i11 = q91Var.N - (i % 12);
                if (i11 < 0) {
                    i11 += 12;
                    i10--;
                }
                int i12 = n91Var.b;
                SparseArray sparseArray2 = (SparseArray) q91Var.W.get((i10 * 100) + i11);
                q91 q91Var2 = n91Var.y;
                boolean z4 = (i10 == n91Var.b && i11 == n91Var.c) ? false : true;
                n91Var.b = i10;
                n91Var.c = i11;
                n91Var.n = sparseArray2;
                if (z4 && n91Var.r != null) {
                    for (int i13 = 0; i13 < n91Var.r.size(); i13++) {
                        ((ImageReceiver) n91Var.r.valueAt(i13)).J();
                        ((ImageReceiver) n91Var.r.valueAt(i13)).n0(null);
                    }
                    n91Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (n91Var.r == null) {
                        n91Var.r = new SparseArray();
                    }
                    int i14 = 0;
                    while (i14 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i14);
                        if (n91Var.r.get(keyAt, r4) == null && ((o91) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.n0(n91Var);
                            z77 z77Var = ((o91) sparseArray2.get(keyAt)).a;
                            if (z77Var != null) {
                                boolean E2 = z77Var.E2();
                                if (z77.Z4(z77Var.k)) {
                                    TLRPC.Document I0 = z77Var.I0();
                                    TLRPC.PhotoSize y = le4.y(I0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    TLRPC.PhotoSize y2 = le4.y(I0.thumbs, ws7.q5, false, r4, false);
                                    if (y == y2) {
                                        y2 = r4;
                                    }
                                    if (y != null) {
                                        if (z77Var.I1 != null) {
                                            imageReceiver.b0(tq5.d(y2, I0), E2 ? "5_5_b" : "44_44", z77Var.I1, null, z77Var, 0);
                                        } else {
                                            imageReceiver.Z(tq5.d(y2, I0), E2 ? "5_5_b" : "44_44", tq5.d(y, I0), "b", null, z77Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    mfc mfcVar = z77Var.k.media;
                                    if ((mfcVar instanceof fgc) && mfcVar.photo != null && !z77Var.p0.isEmpty()) {
                                        TLRPC.PhotoSize y3 = le4.y(z77Var.p0, 50, false, r4, false);
                                        TLRPC.PhotoSize y4 = le4.y(z77Var.p0, ws7.q5, false, y3, false);
                                        if (!z77Var.z0) {
                                            i4 = ((e) q91Var2).currentAccount;
                                            if (!ls3.q(i4).d(z77Var)) {
                                                BitmapDrawable bitmapDrawable2 = z77Var.I1;
                                                if (bitmapDrawable2 != null) {
                                                    imageReceiver.b0(null, null, bitmapDrawable2, null, z77Var, 0);
                                                } else {
                                                    imageReceiver.Z(null, null, tq5.f(y3, z77Var.n0), "b", null, z77Var, 0);
                                                }
                                            }
                                        }
                                        if (y4 == y3) {
                                            y3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable3 = z77Var.I1;
                                        TLObject tLObject = z77Var.n0;
                                        if (bitmapDrawable3 != null) {
                                            tq5 f = tq5.f(y4, tLObject);
                                            String str = E2 ? "5_5_b" : "44_44";
                                            BitmapDrawable bitmapDrawable4 = z77Var.I1;
                                            if (y4 != null) {
                                                bitmapDrawable = bitmapDrawable4;
                                                r19 = y4.size;
                                            } else {
                                                bitmapDrawable = bitmapDrawable4;
                                            }
                                            imageReceiver.X(f, str, null, null, bitmapDrawable, r19, null, z77Var, z77.h6(z77Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.X(tq5.f(y4, tLObject), E2 ? "5_5_b" : "44_44", tq5.f(y3, z77Var.n0), "b", null, y4 != null ? y4.size : 0L, null, z77Var, z77.h6(z77Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.o0(pm.M(22.0f));
                                n91Var.r.put(keyAt, imageReceiver);
                                i14++;
                                sparseArray2 = sparseArray;
                                r4 = 0;
                            }
                        }
                        sparseArray = sparseArray2;
                        i14++;
                        sparseArray2 = sparseArray;
                        r4 = 0;
                    }
                }
                int i15 = i11 + 1;
                n91Var.d = YearMonth.of(i10, i15).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i10, i11, 0);
                n91Var.e = (calendar.get(7) + 6) % 7;
                n91Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i16 = n91Var.d + n91Var.e;
                n91Var.f = ((int) (i16 / 7.0f)) + (i16 % 7 == 0 ? 0 : 1);
                calendar.set(i10, i15, 0);
                n91Var.a.l(rf6.e0(calendar.getTimeInMillis() / 1000, true), false);
                q91Var2.J0(n91Var, false);
                n91Var.c(q91Var.T, q91Var.U);
                n91Var.b(1.0f);
                q91Var.J0(n91Var, false);
                break;
            case 4:
            case 5:
                break;
            case 6:
                s87 s87Var = (s87) obj;
                pv pvVar = s87Var.f;
                int i17 = s87Var.a;
                b87 b87Var = s87Var.r;
                if (b87Var != null && rc9Var.f == 0) {
                    hc2 hc2Var = (hc2) rc9Var.a;
                    hc2Var.setInvalidateSpoilersParent(b87Var.i);
                    hc2Var.R3(pvVar.getMeasuredWidth(), pvVar.getMeasuredHeight());
                    int j1 = hc2Var.getMessageObject() != null ? hc2Var.getMessageObject().j1() : 0;
                    if (i17 == 2) {
                        s87Var.g0.d.b((z77) s87Var.r.f.get(i));
                    }
                    z77 z77Var2 = (z77) s87Var.r.f.get(i);
                    b87 b87Var2 = s87Var.r;
                    hc2Var.O3(z77Var2, (u77) b87Var2.d.get(((z77) b87Var2.f.get(i)).h1()), true, true, false);
                    if (i17 == 1) {
                        hc2Var.setDelegate(new ojh((byte) 23));
                    }
                    if (s87Var.r.f.size() > 1) {
                        hc2Var.B3(i17 == 1, false);
                        boolean z5 = j1 == ((z77) s87Var.r.f.get(i)).j1();
                        b87 b87Var3 = s87Var.r;
                        boolean z6 = b87Var3.g.get(((z77) b87Var3.f.get(i)).j1(), false);
                        hc2Var.D3(z6, z6, z5);
                        break;
                    }
                }
                break;
            default:
                TextView textView2 = (TextView) rc9Var.a;
                v98 v98Var = (v98) obj;
                textView2.setText((CharSequence) v98Var.f.get(i));
                textView2.setTextColor(i == v98Var.d ? v98Var.I : v98Var.H);
                break;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                bt btVar = new bt(context);
                Paint paint = new Paint(1);
                btVar.a = paint;
                Paint paint2 = new Paint(1);
                btVar.b = paint2;
                btVar.setOrientation(1);
                btVar.setWillNotDraw(false);
                at atVar = new at(context);
                btVar.c = atVar;
                atVar.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
                btVar.addView(atVar, g2i.r(58, 58, 1));
                TextView textView = new TextView(context);
                btVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(ave.v0(null, ave.A6, false));
                btVar.addView(textView, g2i.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, pm.M(0.5f)));
                paint2.setColor(-1);
                return new bb9(btVar);
            case 1:
                uv uvVar = (uv) obj;
                iy iyVar = uvVar.x;
                l lVar = uvVar.y;
                return new bb9(i != 0 ? new cx(uvVar.getContext(), lVar, iyVar, 2) : new kw(uvVar.getContext(), lVar, iyVar, 2));
            case 2:
                hd0 hd0Var = (hd0) obj;
                return new bb9(new id0(hd0Var.n3, hd0Var.getContext()));
            case 3:
                return new bb9(new n91((q91) obj, viewGroup.getContext()));
            case 4:
                return new bb9(((k62) obj).P);
            case 5:
                return new bb9(new wb((byte) 8, ((c82) obj).getContext(), this));
            case 6:
                Context context2 = viewGroup.getContext();
                s87 s87Var = (s87) obj;
                y87 y87Var = s87Var.g0;
                r87 r87Var = new r87(this, context2, y87Var.x, s87Var.N, y87Var.J);
                r87Var.setClipChildren(false);
                r87Var.setClipToPadding(false);
                r87Var.setDelegate(new ej4(this, (byte) 18));
                return new bb9(r87Var);
            default:
                aa6 aa6Var = new aa6(viewGroup.getContext(), null);
                aa6Var.setGravity(17);
                aa6Var.setTypeface(pm.o());
                aa6Var.setTextSize(1, 14.0f);
                aa6Var.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
                aa6Var.setEllipsize(TextUtils.TruncateAt.END);
                aa6Var.setSingleLine();
                aa6Var.setMaxLines(1);
                aa6Var.setLayoutParams(new dc9(-2, pm.M(28.0f)));
                u8i.b(aa6Var, 0.075f, 1.4f);
                return new bb9(aa6Var);
        }
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        int i;
        int i2;
        switch (this.c) {
            case 6:
                s87 s87Var = (s87) this.d;
                n87 n87Var = s87Var.e;
                y87 y87Var = s87Var.g0;
                if (s87Var.r != null && (i = s87Var.a) != 1) {
                    View view = rc9Var.a;
                    if (view instanceof hc2) {
                        hc2 hc2Var = (hc2) view;
                        if (i != 0) {
                            hc2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            u77 c = s87Var.c(hc2Var.getMessageObject());
                            hc2Var.setDrawSelectionBackground(c == null);
                            hc2Var.D3(true, c == null, false);
                            d87 d87Var = y87Var.d;
                            if (!d87Var.i && d87Var.d != null && s87Var.d(hc2Var)) {
                                z77 messageObject = hc2Var.getMessageObject();
                                d87 d87Var2 = y87Var.d;
                                nu1 nu1Var = d87Var2.d;
                                if (nu1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = d87Var2.e) < 0 || d87Var2.f <= i2)) {
                                    String str = nu1Var.i;
                                    int[] g = str == null ? null : kp9.g(messageObject, str, nu1Var.o);
                                    d87 d87Var3 = y87Var.d;
                                    if (g != null) {
                                        d87Var3.e = g[0];
                                        d87Var3.f = g[1];
                                    } else {
                                        d87Var3.e = 0;
                                        d87Var3.f = Math.min(gg7.w1(y87Var.x).r4.f2.f(), nu1.d(messageObject));
                                    }
                                }
                            }
                            d87 d87Var4 = y87Var.d;
                            if (!d87Var4.i && d87Var4.d != null && d87Var4.e >= 0 && s87Var.d(hc2Var) && !n87Var.w()) {
                                d87 d87Var5 = y87Var.d;
                                n87Var.a0(hc2Var, d87Var5.e, d87Var5.f);
                                if (s87Var.f0) {
                                    s87Var.P = D(hc2Var, y87Var.d.e, false);
                                    s87Var.Q = D(hc2Var, y87Var.d.f, true);
                                    s87Var.R = true;
                                    s87Var.f0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(rc9 rc9Var, int i) {
    }

    private final void F(rc9 rc9Var, int i) {
    }
}
