// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.time.YearMonth;
import java.util.ArrayList;
import java.util.Calendar;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xs extends d89 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xs(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static int D(nb2 nb2Var, int i, boolean z) {
        int u;
        ArrayList arrayList;
        CharSequence charSequence;
        float lineBottom;
        l57 l57Var;
        if (nb2Var != null) {
            tb2 tb2Var = nb2Var.Vb;
            n57 messageObject = nb2Var.getMessageObject();
            if (messageObject != null) {
                if (messageObject.z2 != null) {
                    nb2Var.j3(true);
                    al9 al9Var = messageObject.z2;
                    ArrayList arrayList2 = al9Var.n;
                    int size = arrayList2.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        int intValue = ((Integer) al9Var.o.get(size)).intValue();
                        if (i < intValue) {
                            size--;
                        } else {
                            Layout a = ((ote) arrayList2.get(size)).a();
                            if (a != null) {
                                int lineForOffset = a.getLineForOffset(Math.min(i - intValue, a.getText().length()));
                                return ((ote) arrayList2.get(size)).getY() + nb2Var.x0 + (z ? a.getLineBottom(lineForOffset) : a.getLineTop(lineForOffset));
                            }
                        }
                    }
                } else if (messageObject.h1() == 0) {
                    if (TextUtils.isEmpty(messageObject.z) || (l57Var = nb2Var.s3) == null) {
                        nb2Var.j3(true);
                        int i2 = nb2Var.x0;
                        CharSequence charSequence2 = messageObject.v;
                        ArrayList arrayList3 = messageObject.C2;
                        u = nb2Var.y1 ? s98.u(10.0f, nb2Var.Z1, i2) : i2;
                        arrayList = arrayList3;
                        charSequence = charSequence2;
                    } else {
                        u = (int) nb2Var.z3;
                        charSequence = messageObject.z;
                        arrayList = l57Var.f;
                    }
                    if (arrayList != null && charSequence != null) {
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            k57 k57Var = (k57) arrayList.get(i3);
                            StaticLayout staticLayout = k57Var.e;
                            String charSequence3 = staticLayout.getText().toString();
                            int i4 = k57Var.n;
                            if (i > i4) {
                                if (i - i4 > charSequence3.length() - 1) {
                                    lineBottom = u + ((int) (k57Var.t(arrayList, tb2Var) + k57Var.f + k57Var.w));
                                } else {
                                    int lineForOffset2 = staticLayout.getLineForOffset(i - k57Var.n);
                                    lineBottom = (z ? staticLayout.getLineBottom(lineForOffset2) : staticLayout.getLineTop(lineForOffset2)) + k57Var.t(arrayList, tb2Var) + u + k57Var.f;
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

    @Override // d89
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((ct) obj).i3.size();
            case 1:
                bjc bjcVar = ((uv) obj).s;
                if (bjcVar != null) {
                    return bjcVar.items.size();
                }
                return 0;
            case 2:
                return ((gd0) obj).i3.size() + 1;
            case 3:
                return ((k91) obj).O;
            case 4:
            case 5:
                return 1;
            case 6:
                p57 p57Var = ((f67) obj).r;
                if (p57Var != null) {
                    return p57Var.f.size();
                }
                return 0;
            case 7:
                return ((c78) obj).f.size();
            default:
                return ((f19) obj).s;
        }
    }

    @Override // d89
    public final long c(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 2:
                if (i >= ((gd0) obj).i3.size()) {
                    return 1L;
                }
                return ((fd0) r3.get(i)).a;
            case 3:
                k91 k91Var = (k91) obj;
                return ((k91Var.M - (i / 12)) * 100) + (k91Var.N - (i % 12));
            default:
                return super.c(i);
        }
    }

    @Override // d89
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 1:
                ArrayList<oic> arrayList = ((uv) obj).s.items;
                return !(arrayList.get((arrayList.size() - i) - 1) instanceof bkc) ? 1 : 0;
            case 2:
                return i < ((gd0) obj).i3.size() ? 0 : 1;
            case 6:
                return 0;
            case 8:
                f19 f19Var = (f19) obj;
                q09 q09Var = (q09) f19Var.n.get(f19Var.f(i));
                return (q09Var.b == null || i != q09Var.d) ? 1 : 0;
            default:
                return super.d(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x040c  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [ave, boolean[], bwe] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v15, types: [android.view.View, java.lang.Object, qnc] */
    /* JADX WARN: Type inference failed for: r4v16 */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        ?? r12;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        SparseArray sparseArray;
        Drawable drawable;
        int i4;
        boolean z3;
        byte b = this.c;
        ?? r4 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                bt btVar = (bt) z89Var.a;
                p36 p36Var = (p36) ((ct) obj).i3.get(i);
                int i5 = bt.h;
                at atVar = btVar.c;
                int i6 = p36Var.b;
                int i7 = p36Var.d;
                atVar.setImageResource(i6);
                TextView textView = btVar.d;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                if (!p36Var.e || yhf.n()) {
                    marginLayoutParams.rightMargin = 0;
                    r12 = 0;
                    textView.setText(md6.M0(i7, null));
                } else {
                    SpannableString spannableString = new SpannableString("d ".concat(md6.M0(i7, null)));
                    jm2 jm2Var = new jm2(R.drawable.msg_mini_premiumlock, 0);
                    jm2Var.n = 1;
                    jm2Var.c(pm.M(13.0f));
                    spannableString.setSpan(jm2Var, 0, 1, 33);
                    marginLayoutParams.rightMargin = pm.M(4.0f);
                    textView.setText(spannableString);
                    r12 = 0;
                }
                btVar.b(e2i.a(p36Var), false);
                int M = pm.M(18.0f);
                int i8 = eve.c6;
                fwe.R(atVar, eve.h0(M, M, M, M, 0, eve.v0(r12, i8, false), -16777216), r12, fwe.M(i8), r12);
                atVar.setForeground(p36Var.c);
                break;
            case 1:
                uv uvVar = (uv) obj;
                tv tvVar = uvVar.w;
                oic oicVar = uvVar.s.items.get((r4.size() - i) - 1);
                int i9 = z89Var.f;
                View view = z89Var.a;
                if (i9 != 0) {
                    cx cxVar = (cx) view;
                    cxVar.a0 = (f57) tvVar.b.get(oicVar);
                    okc okcVar = (okc) oicVar;
                    cxVar.b(okcVar, (dx) uvVar.y.H.f(okcVar.video_id), false, true);
                    break;
                } else {
                    kw kwVar = (kw) view;
                    kwVar.V = (f57) tvVar.b.get(oicVar);
                    kwVar.a((bkc) oicVar, uvVar.x.I.cached_page, false, true);
                    break;
                }
            case 2:
                gd0 gd0Var = (gd0) obj;
                kd0 kd0Var = gd0Var.n3;
                ArrayList arrayList = gd0Var.i3;
                hd0 hd0Var = (hd0) z89Var.a;
                if (z89Var.f != 0) {
                    hd0Var.d = true;
                    i2 = ((e) kd0Var).currentAccount;
                    boolean z4 = !yhf.h(i2).p();
                    if (hd0Var.w != z4) {
                        hd0Var.w = z4;
                        hd0Var.invalidate();
                    }
                    hd0Var.a = gd0Var.m3;
                    boolean z5 = gd0Var.k3 == 1;
                    if (hd0Var.c != z5) {
                        hd0Var.c = z5;
                        hd0Var.invalidate();
                        break;
                    }
                } else {
                    hd0Var.d = false;
                    fd0 fd0Var = (fd0) arrayList.get(i);
                    if (fd0Var.b) {
                        i3 = ((e) kd0Var).currentAccount;
                        if (!yhf.h(i3).p()) {
                            z = true;
                            if (hd0Var.w != z) {
                                hd0Var.w = z;
                                hd0Var.invalidate();
                            }
                            hd0Var.a = fd0Var;
                            z2 = gd0Var.k3 == ((fd0) arrayList.get(i)).a;
                            if (hd0Var.c == z2) {
                                hd0Var.c = z2;
                                hd0Var.invalidate();
                                break;
                            }
                        }
                    }
                    z = false;
                    if (hd0Var.w != z) {
                    }
                    hd0Var.a = fd0Var;
                    if (gd0Var.k3 == ((fd0) arrayList.get(i)).a) {
                    }
                    if (hd0Var.c == z2) {
                    }
                }
                break;
            case 3:
                h91 h91Var = (h91) z89Var.a;
                k91 k91Var = (k91) obj;
                int i10 = k91Var.M - (i / 12);
                int i11 = k91Var.N - (i % 12);
                if (i11 < 0) {
                    i11 += 12;
                    i10--;
                }
                int i12 = h91Var.b;
                SparseArray sparseArray2 = (SparseArray) k91Var.W.get((i10 * 100) + i11);
                k91 k91Var2 = h91Var.y;
                Object[] objArr = (i10 == h91Var.b && i11 == h91Var.c) ? false : true;
                h91Var.b = i10;
                h91Var.c = i11;
                h91Var.n = sparseArray2;
                if (objArr != false && h91Var.r != null) {
                    for (int i13 = 0; i13 < h91Var.r.size(); i13++) {
                        ((ImageReceiver) h91Var.r.valueAt(i13)).J();
                        ((ImageReceiver) h91Var.r.valueAt(i13)).n0(null);
                    }
                    h91Var.r = null;
                }
                if (sparseArray2 != null) {
                    if (h91Var.r == null) {
                        h91Var.r = new SparseArray();
                    }
                    int i14 = 0;
                    while (i14 < sparseArray2.size()) {
                        int keyAt = sparseArray2.keyAt(i14);
                        if (h91Var.r.get(keyAt, r4) == null && ((i91) sparseArray2.get(keyAt)).g) {
                            ImageReceiver imageReceiver = new ImageReceiver(r4);
                            imageReceiver.n0(h91Var);
                            n57 n57Var = ((i91) sparseArray2.get(keyAt)).a;
                            if (n57Var != null) {
                                boolean E2 = n57Var.E2();
                                if (n57.Z4(n57Var.k)) {
                                    dsb I0 = n57Var.I0();
                                    qnc y = sc4.y(I0.thumbs, 50, false, r4, false);
                                    sparseArray = sparseArray2;
                                    qnc y2 = sc4.y(I0.thumbs, jq7.q5, false, r4, false);
                                    if (y == y2) {
                                        y2 = r4;
                                    }
                                    if (y != null) {
                                        if (n57Var.I1 != null) {
                                            imageReceiver.b0(vo5.c(y2, I0), E2 ? "5_5_b" : "44_44", n57Var.I1, null, n57Var, 0);
                                        } else {
                                            imageReceiver.Z(vo5.c(y2, I0), E2 ? "5_5_b" : "44_44", vo5.c(y, I0), "b", null, n57Var, 0);
                                        }
                                    }
                                } else {
                                    sparseArray = sparseArray2;
                                    fec fecVar = n57Var.k.media;
                                    if ((fecVar instanceof zec) && fecVar.photo != null && !n57Var.p0.isEmpty()) {
                                        qnc y3 = sc4.y(n57Var.p0, 50, false, r4, false);
                                        qnc y4 = sc4.y(n57Var.p0, jq7.q5, false, y3, false);
                                        if (!n57Var.z0) {
                                            i4 = ((e) k91Var2).currentAccount;
                                            if (!cr3.q(i4).d(n57Var)) {
                                                Drawable drawable2 = n57Var.I1;
                                                if (drawable2 != null) {
                                                    imageReceiver.b0(null, null, drawable2, null, n57Var, 0);
                                                } else {
                                                    imageReceiver.Z(null, null, vo5.f(y3, n57Var.n0), "b", null, n57Var, 0);
                                                }
                                            }
                                        }
                                        if (y4 == y3) {
                                            y3 = r4;
                                        }
                                        BitmapDrawable bitmapDrawable = n57Var.I1;
                                        TLObject tLObject = n57Var.n0;
                                        if (bitmapDrawable != null) {
                                            vo5 f = vo5.f(y4, tLObject);
                                            String str = E2 ? "5_5_b" : "44_44";
                                            Drawable drawable3 = n57Var.I1;
                                            if (y4 != null) {
                                                drawable = drawable3;
                                                r19 = y4.size;
                                            } else {
                                                drawable = drawable3;
                                            }
                                            imageReceiver.X(f, str, null, null, drawable, r19, null, n57Var, n57.h6(n57Var.k) ? 2 : 1);
                                        } else {
                                            imageReceiver.X(vo5.f(y4, tLObject), E2 ? "5_5_b" : "44_44", vo5.f(y3, n57Var.n0), "b", null, y4 != null ? y4.size : 0L, null, n57Var, n57.h6(n57Var.k) ? 2 : 1);
                                        }
                                    }
                                }
                                imageReceiver.o0(pm.M(22.0f));
                                h91Var.r.put(keyAt, imageReceiver);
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
                h91Var.d = YearMonth.of(i10, i15).lengthOfMonth();
                Calendar calendar = Calendar.getInstance();
                calendar.set(i10, i11, 0);
                h91Var.e = (calendar.get(7) + 6) % 7;
                h91Var.h = (int) (calendar.getTimeInMillis() / 1000);
                int i16 = h91Var.d + h91Var.e;
                h91Var.f = ((int) (i16 / 7.0f)) + (i16 % 7 == 0 ? 0 : 1);
                calendar.set(i10, i15, 0);
                h91Var.a.l(md6.e0(calendar.getTimeInMillis() / 1000, true), false);
                k91Var2.J0(h91Var, false);
                h91Var.c(k91Var.T, k91Var.U);
                h91Var.b(1.0f);
                k91Var.J0(h91Var, false);
                break;
            case 4:
            case 5:
                break;
            case 6:
                f67 f67Var = (f67) obj;
                pv pvVar = f67Var.f;
                int i17 = f67Var.a;
                p57 p57Var = f67Var.r;
                if (p57Var != null && z89Var.f == 0) {
                    nb2 nb2Var = (nb2) z89Var.a;
                    nb2Var.setInvalidateSpoilersParent(p57Var.i);
                    nb2Var.R3(pvVar.getMeasuredWidth(), pvVar.getMeasuredHeight());
                    int j1 = nb2Var.getMessageObject() != null ? nb2Var.getMessageObject().j1() : 0;
                    if (i17 == 2) {
                        f67Var.g0.d.b((n57) f67Var.r.f.get(i));
                    }
                    n57 n57Var2 = (n57) f67Var.r.f.get(i);
                    p57 p57Var2 = f67Var.r;
                    nb2Var.O3(n57Var2, (i57) p57Var2.d.get(((n57) p57Var2.f.get(i)).h1()), true, true, false);
                    if (i17 == 1) {
                        nb2Var.setDelegate(new hjh((byte) 23));
                    }
                    if (f67Var.r.f.size() > 1) {
                        nb2Var.B3(i17 == 1, false);
                        z3 = j1 == ((n57) f67Var.r.f.get(i)).j1();
                        p57 p57Var3 = f67Var.r;
                        boolean z6 = p57Var3.g.get(((n57) p57Var3.f.get(i)).j1(), false);
                        nb2Var.D3(z6, z6, z3);
                        break;
                    }
                }
                break;
            case 7:
                TextView textView2 = (TextView) z89Var.a;
                c78 c78Var = (c78) obj;
                textView2.setText((CharSequence) c78Var.f.get(i));
                textView2.setTextColor(i == c78Var.d ? c78Var.I : c78Var.H);
                break;
            default:
                f19 f19Var = (f19) obj;
                q09 q09Var = (q09) f19Var.n.get(f19Var.f(i));
                int i18 = z89Var.f;
                View view2 = z89Var.a;
                if (i18 == 0) {
                    p09 p09Var = (p09) view2;
                    String str2 = q09Var.b;
                    z3 = !f19Var.x && q09Var.a == 2;
                    TextView textView3 = p09Var.b;
                    TextView textView4 = p09Var.a;
                    textView4.setText(str2 != null ? str2.replace('\n', ' ') : null);
                    textView4.setTextColor(p09Var.c.y);
                    textView3.setVisibility(z3 ? 0 : 8);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView4.getLayoutParams();
                    int M2 = pm.M(15.0f) + (z3 ? pm.M(6.0f) + pm.M(20.0f) + pm.M(12.0f) + ((int) Math.ceil(qm8.e(textView3, textView3.getPaint()))) : 0);
                    if (layoutParams.rightMargin != M2) {
                        layoutParams.rightMargin = M2;
                        textView4.setLayoutParams(layoutParams);
                        break;
                    }
                } else {
                    ((n09) view2).set((dsb) q09Var.c.get((i - q09Var.d) - (q09Var.b != null ? 1 : 0)));
                    break;
                }
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View n09Var;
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
                btVar.addView(atVar, f2i.r(58, 58, 1));
                TextView textView = new TextView(context);
                btVar.d = textView;
                textView.setSingleLine();
                textView.setTextSize(1, 13.0f);
                textView.setTextColor(eve.v0(null, eve.A6, false));
                btVar.addView(textView, f2i.t(-2, -2, 1, 0, 4, 0, 0));
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(Math.max(2, pm.M(0.5f)));
                paint2.setColor(-1);
                return new k79(btVar);
            case 1:
                uv uvVar = (uv) obj;
                hy hyVar = uvVar.x;
                l lVar = uvVar.y;
                return new k79(i != 0 ? new cx(uvVar.getContext(), lVar, hyVar, 2) : new kw(uvVar.getContext(), lVar, hyVar, 2));
            case 2:
                gd0 gd0Var = (gd0) obj;
                return new k79(new hd0(gd0Var.n3, gd0Var.getContext()));
            case 3:
                return new k79(new h91((k91) obj, viewGroup.getContext()));
            case 4:
                return new k79(((x52) obj).P);
            case 5:
                return new k79(new wb((byte) 8, ((l72) obj).getContext(), this));
            case 6:
                Context context2 = viewGroup.getContext();
                f67 f67Var = (f67) obj;
                k67 k67Var = f67Var.g0;
                e67 e67Var = new e67(this, context2, k67Var.x, f67Var.N, k67Var.J);
                e67Var.setClipChildren(false);
                e67Var.setClipToPadding(false);
                e67Var.setDelegate(new ya3((Object) this, (byte) 28));
                return new k79(e67Var);
            case 7:
                x76 x76Var = new x76(viewGroup.getContext(), null);
                x76Var.setGravity(17);
                x76Var.setTypeface(pm.o());
                x76Var.setTextSize(1, 14.0f);
                x76Var.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
                x76Var.setEllipsize(TextUtils.TruncateAt.END);
                x76Var.setSingleLine();
                x76Var.setMaxLines(1);
                x76Var.setLayoutParams(new l89(-2, pm.M(28.0f)));
                bai.b(x76Var, 0.075f, 1.4f);
                return new k79(x76Var);
            default:
                f19 f19Var = (f19) obj;
                if (i == 0) {
                    n09Var = new p09(f19Var, viewGroup.getContext());
                    n09Var.setLayoutParams(new l89(-1, pm.M(44.0f)));
                } else {
                    n09Var = new n09(viewGroup.getContext(), f19Var.a);
                    n09Var.setLayoutParams(new l89(-1, -2));
                }
                return new m09(n09Var);
        }
    }

    @Override // d89
    public final void y(z89 z89Var) {
        int i;
        int i2;
        switch (this.c) {
            case 6:
                f67 f67Var = (f67) this.d;
                jt1 jt1Var = f67Var.e;
                k67 k67Var = f67Var.g0;
                if (f67Var.r != null && (i = f67Var.a) != 1) {
                    View view = z89Var.a;
                    if (view instanceof nb2) {
                        nb2 nb2Var = (nb2) view;
                        if (i != 0) {
                            nb2Var.setDrawSelectionBackground(false);
                            break;
                        } else {
                            i57 c = f67Var.c(nb2Var.getMessageObject());
                            nb2Var.setDrawSelectionBackground(c == null);
                            nb2Var.D3(true, c == null, false);
                            r57 r57Var = k67Var.d;
                            if (!r57Var.i && r57Var.d != null && f67Var.d(nb2Var)) {
                                n57 messageObject = nb2Var.getMessageObject();
                                r57 r57Var2 = k67Var.d;
                                bu1 bu1Var = r57Var2.d;
                                if (bu1Var.m && messageObject != null && messageObject.z2 != null && ((i2 = r57Var2.e) < 0 || r57Var2.f <= i2)) {
                                    String str = bu1Var.i;
                                    int[] g = str == null ? null : el9.g(messageObject, str, bu1Var.o);
                                    r57 r57Var3 = k67Var.d;
                                    if (g != null) {
                                        r57Var3.e = g[0];
                                        r57Var3.f = g[1];
                                    } else {
                                        r57Var3.e = 0;
                                        r57Var3.f = Math.min(rd7.w1(k67Var.x).r4.f2.f(), bu1.d(messageObject));
                                    }
                                }
                            }
                            r57 r57Var4 = k67Var.d;
                            if (!r57Var4.i && r57Var4.d != null && r57Var4.e >= 0 && f67Var.d(nb2Var) && !jt1Var.w()) {
                                r57 r57Var5 = k67Var.d;
                                jt1Var.b0(nb2Var, r57Var5.e, r57Var5.f);
                                if (f67Var.f0) {
                                    f67Var.P = D(nb2Var, k67Var.d.e, false);
                                    f67Var.Q = D(nb2Var, k67Var.d.f, true);
                                    f67Var.R = true;
                                    f67Var.f0 = false;
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void E(z89 z89Var, int i) {
    }

    private final void F(z89 z89Var, int i) {
    }
}
