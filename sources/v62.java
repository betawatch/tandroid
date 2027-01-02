// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v62 extends z79 {
    public final /* synthetic */ byte c;
    public final Context d;
    public Object e;
    public Object f;
    public final /* synthetic */ Object h;

    public v62(lda ldaVar, Context context) {
        this.c = (byte) 2;
        this.h = ldaVar;
        this.e = new ArrayList();
        this.f = new xj6();
        this.d = context;
        E();
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        switch (this.c) {
            case 0:
                if (z89Var.f == 0) {
                    break;
                }
                break;
            case 1:
                int i = z89Var.f;
                if (i == 1 || i == 3) {
                    break;
                }
                break;
            default:
                if (z89Var.f != 1) {
                    break;
                }
                break;
        }
        return true;
    }

    public final void E() {
        klb klbVar;
        ArrayList arrayList = (ArrayList) this.e;
        arrayList.clear();
        xj6 xj6Var = (xj6) this.f;
        xj6Var.b();
        lda ldaVar = (lda) this.h;
        long j = yhf.h(ldaVar.a).n;
        if (ldaVar.T1) {
            eda edaVar = new eda();
            edaVar.id = Long.MAX_VALUE;
            arrayList.add(edaVar);
            xj6Var.k(edaVar.id, edaVar);
        }
        if (!rd7.w1(ldaVar.a).H.isEmpty()) {
            krb krbVar = (krb) rd7.w1(ldaVar.a).H.get(0);
            arrayList.add(krbVar);
            xj6Var.k(krbVar.id, krbVar);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = rd7.w1(ldaVar.a).y;
        for (int i = 0; i < arrayList3.size(); i++) {
            krb krbVar2 = (krb) arrayList3.get(i);
            if (krbVar2 instanceof yrb) {
                long j2 = krbVar2.id;
                if (j2 != j && !pth.B(j2)) {
                    if (pth.D(krbVar2.id)) {
                        if (krbVar2.folder_id == 1) {
                            arrayList2.add(krbVar2);
                        } else {
                            arrayList.add(krbVar2);
                        }
                        xj6Var.k(krbVar2.id, krbVar2);
                    } else {
                        jlb O0 = rd7.w1(ldaVar.a).O0(Long.valueOf(-krbVar2.id));
                        if (O0 != null && !lc2.r0(O0) && ((!O0.gigagroup || lc2.N(O0)) && (!lc2.T(O0) || O0.creator || (((klbVar = O0.admin_rights) != null && klbVar.post_messages) || O0.megagroup)))) {
                            if (krbVar2.folder_id == 1) {
                                arrayList2.add(krbVar2);
                            } else {
                                arrayList.add(krbVar2);
                            }
                            xj6Var.k(krbVar2.id, krbVar2);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList2);
        ku1 ku1Var = ldaVar.Z1;
        if (ku1Var != null) {
            int i2 = ku1Var.a;
            if (i2 == 1) {
                ArrayList arrayList4 = new ArrayList(arrayList.subList(0, Math.min(4, arrayList.size())));
                arrayList.clear();
                arrayList.addAll(arrayList4);
            } else if (i2 == 2) {
                while (!arrayList.isEmpty() && arrayList.size() < 80) {
                    arrayList.add((krb) b50.g(1, arrayList));
                }
            }
        }
        f();
    }

    @Override // d89
    public final int b() {
        switch (this.c) {
            case 0:
                return ((ArrayList) this.e).size() + 2;
            case 1:
                return ((gv3) this.h).w;
            default:
                int size = ((ArrayList) this.e).size();
                return size != 0 ? size + 1 : size;
        }
    }

    @Override // d89
    public final int d(int i) {
        switch (this.c) {
            case 0:
                if (i == 0) {
                    return 1;
                }
                return i != b() - 1 ? 0 : 2;
            case 1:
                gv3 gv3Var = (gv3) this.h;
                if (i == 0) {
                    return 2;
                }
                if (i == gv3Var.h) {
                    return 1;
                }
                return i == gv3Var.s ? 0 : 3;
            default:
                return i == 0 ? 1 : 0;
        }
    }

    @Override // d89
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                ((x62) this.h).d0();
                break;
            default:
                super.f();
                break;
        }
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        byte b = this.c;
        Object obj = this.h;
        Object obj2 = null;
        switch (b) {
            case 0:
                if (z89Var.f == 0) {
                    k29 k29Var = (k29) z89Var.a;
                    boolean z = i != b() + (-2);
                    ArrayList arrayList = (ArrayList) this.e;
                    int i2 = i - 1;
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        obj2 = arrayList.get(i2);
                    }
                    if (obj2 instanceof o29) {
                        o29 o29Var = (o29) obj2;
                        k29Var.a(o29Var, (String) this.f, z);
                        k29Var.d.a(((x62) obj).Q.contains(Integer.valueOf(o29Var.a)), false);
                        break;
                    }
                }
                break;
            case 1:
                gv3 gv3Var = (gv3) obj;
                int i3 = z89Var.f;
                View view = z89Var.a;
                if (i3 == 0) {
                    mse mseVar = (mse) view;
                    if (i == gv3Var.s) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        int i4 = gv3Var.x;
                        if (i4 == 0) {
                            spannableStringBuilder.append((CharSequence) md6.M0(2131751135, null));
                        } else if (i4 == 1) {
                            spannableStringBuilder.append((CharSequence) md6.M0(2131751134, null));
                        }
                        if (yda.q.length() > 0) {
                            spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) pm.X2(md6.M0(2131742118, null)));
                        }
                        mseVar.setText(spannableStringBuilder);
                        break;
                    }
                } else if (i3 == 1) {
                    wre wreVar = (wre) view;
                    wreVar.g(-1, eve.k6);
                    if (((Drawable) this.e) == null) {
                        Context context = this.d;
                        this.e = context.getResources().getDrawable(R.drawable.poll_add_circle);
                        this.f = context.getResources().getDrawable(R.drawable.poll_add_plus);
                    }
                    Drawable drawable = (Drawable) this.e;
                    Drawable drawable2 = (Drawable) this.f;
                    int i5 = eve.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    fwe.x(wreVar, drawable, i5, null, mode);
                    fwe.x(wreVar, drawable2, eve.e7, null, mode);
                    wreVar.p(md6.M0(2131745191, null), new mm2(drawable, drawable2), gv3Var.n != -1);
                    wreVar.getImageView().setPadding(0, pm.M(7.0f), 0, 0);
                    break;
                } else if (i3 == 3) {
                    xe5 xe5Var = (xe5) view;
                    Long l = (Long) gv3Var.e.get(i - gv3Var.n);
                    long longValue = l.longValue();
                    if (!pth.D(longValue)) {
                        xe5Var.e(gv3Var.getMessagesController().O0(Long.valueOf(-longValue)), null, null, i != gv3Var.r - 1);
                        break;
                    } else {
                        xe5Var.e(gv3Var.getMessagesController().b2(l), null, null, i != gv3Var.r - 1);
                        break;
                    }
                }
                break;
            default:
                lda ldaVar = (lda) obj;
                if (z89Var.f == 0) {
                    oda odaVar = (oda) z89Var.a;
                    ArrayList arrayList2 = (ArrayList) this.e;
                    int i6 = i - 1;
                    krb krbVar = (i6 < 0 || i6 >= arrayList2.size()) ? null : (krb) arrayList2.get(i6);
                    if (krbVar != null) {
                        odaVar.d((xvb) ldaVar.P1.get(krbVar), rd7.w1(ldaVar.a).F2(krbVar.id), false);
                        long j = krbVar.id;
                        odaVar.c(j, ldaVar.O1.h(j) >= 0, null);
                        break;
                    }
                }
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View k29Var;
        FrameLayout frameLayout;
        View view;
        byte b = this.c;
        float f = 56.0f;
        Context context = this.d;
        Object obj = this.h;
        switch (b) {
            case 0:
                if (i == 0) {
                    k29Var = new k29(((x62) obj).c, context, false);
                } else if (i != 1) {
                    k29Var = new View(context);
                    k29Var.setTag(-33024);
                } else {
                    k29Var = new View(context);
                    k29Var.setLayoutParams(new l89(-1, pm.M(56.0f)));
                    k29Var.setTag(-33024);
                }
                return new k79(k29Var);
            case 1:
                gv3 gv3Var = (gv3) obj;
                if (i == 0) {
                    FrameLayout mseVar = new mse(context);
                    fwe.Z(mseVar, context, R.drawable.greydivider_bottom, eve.V6);
                    frameLayout = mseVar;
                } else if (i != 1) {
                    byte b2 = 2;
                    if (i != 2) {
                        FrameLayout xe5Var = new xe5(context, 0, 0, false);
                        ImageView m = vd4.m(context, R.drawable.list_reorder);
                        m.setScaleType(ImageView.ScaleType.CENTER);
                        xe5Var.setTag(R.id.object_tag, m);
                        xe5Var.addView(m, f2i.d(40, -1.0f, (md6.a0 ? 3 : 5) | 16, 10.0f, 0.0f, 10.0f, 0.0f));
                        m.setOnTouchListener(new h8(this, xe5Var, b2));
                        fwe.s(m, eve.V8, null, PorterDuff.Mode.MULTIPLY);
                        frameLayout = xe5Var;
                    } else {
                        fv3 fv3Var = new fv3(gv3Var, context);
                        gv3Var.f = fv3Var;
                        frameLayout = fv3Var;
                    }
                } else {
                    FrameLayout wreVar = new wre(context);
                    fwe.h(eve.X5, null, wreVar);
                    frameLayout = wreVar;
                }
                return new k79(frameLayout);
            default:
                lda ldaVar = (lda) obj;
                if (i != 0) {
                    view = new View(context);
                    if (ldaVar.b2 && ldaVar.i2[1] != null) {
                        f = 109.0f;
                    }
                    view.setLayoutParams(new l89(-1, pm.M(f)));
                } else {
                    dda ddaVar = new dda(this, context, ldaVar.K0);
                    ddaVar.setLayoutParams(new l89(-1, pm.M(100.0f)));
                    view = ddaVar;
                }
                return new k79(view);
        }
    }

    @Override // d89
    public final void y(z89 z89Var) {
        switch (this.c) {
            case 1:
                int i = z89Var.f;
                if (i == 3 || i == 1) {
                    fwe.h(eve.X5, null, z89Var.a);
                    break;
                }
                break;
        }
    }

    public v62(gv3 gv3Var, Context context) {
        this.c = (byte) 1;
        this.h = gv3Var;
        this.d = context;
    }

    public v62(x62 x62Var, Context context) {
        this.c = (byte) 0;
        this.h = x62Var;
        this.e = new ArrayList();
        this.d = context;
    }
}
