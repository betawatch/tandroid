// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yj5 extends zf9 {
    public final Context c;
    public final m4a d;
    public wj5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ zj5 x;

    public yj5(zj5 zj5Var, Context context) {
        this.x = zj5Var;
        this.c = context;
        m4a m4aVar = new m4a(true);
        this.d = m4aVar;
        m4aVar.a = new xj5(this);
    }

    @Override // fg9
    public final void A(bh9 bh9Var) {
        View view = bh9Var.a;
        if (view instanceof cq6) {
            ((cq6) view).a();
        }
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        View view = bh9Var.a;
        return !((view instanceof cq6) && this.x.V1.contains(Long.valueOf(((cq6) view).getUserId()))) && bh9Var.f == 0;
    }

    @Override // fg9
    public final int b() {
        return this.f;
    }

    @Override // fg9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // fg9
    public final void f() {
        this.f = 1;
        m4a m4aVar = this.d;
        int size = m4aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = m4aVar.e.size();
        if (size2 != 0) {
            int i2 = this.f;
            this.w = i2;
            this.f = size2 + 1 + i2;
        } else {
            this.w = -1;
        }
        int i3 = this.f;
        this.f = i3 + 1;
        this.r = i3;
        super.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x006e  */
    @Override // fg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(bh9 bh9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User X1;
        int size;
        String str;
        boolean z2;
        int size2;
        m4a m4aVar = this.d;
        ArrayList arrayList = m4aVar.e;
        ArrayList arrayList2 = m4aVar.g;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                sb5 sb5Var = (sb5) view;
                if (i == this.s) {
                    sb5Var.setText(fi6.M0(2131752343, null));
                    return;
                } else {
                    if (i == this.w) {
                        sb5Var.setText(fi6.M0(2131749273, null));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i3 = this.s;
        if (i3 >= 0 && i > i3) {
            if (i < arrayList2.size() + i3 + 1) {
                tLObject = (TLObject) arrayList2.get((i - this.s) - 1);
                z = tLObject instanceof TLRPC.User;
                zj5 zj5Var = this.x;
                if (z) {
                    X1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    X1 = ij7.s1(zj5Var.a).X1(Long.valueOf(xa7.C1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    X1 = ij7.s1(zj5Var.a).X1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = klc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = m4aVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = m4aVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int B1 = bm.B1(p, str2);
                                if (B1 != -1) {
                                    int length = str2.length();
                                    if (B1 == 0) {
                                        length++;
                                    } else {
                                        B1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(vxb.v0(null, vxb.Yg, false)), B1, length + B1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = klc.r(X1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int B12 = bm.B1(r, str);
                            if (B12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(vxb.v0(null, vxb.Yg, false)), B12, str.length() + B12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        cq6 cq6Var = (cq6) view;
                        cq6Var.setTag(Integer.valueOf(i));
                        cq6Var.setCustomImageVisible(zj5Var.V1.contains(Long.valueOf(X1.id)));
                        cq6Var.c(X1, spannableStringBuilder, p, false);
                    }
                    i -= i4;
                }
                str = null;
                z2 = false;
                if (z2) {
                }
                p = null;
                if (str != null) {
                }
                cq6 cq6Var2 = (cq6) view;
                cq6Var2.setTag(Integer.valueOf(i));
                cq6Var2.setCustomImageVisible(zj5Var.V1.contains(Long.valueOf(X1.id)));
                cq6Var2.c(X1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                zj5 zj5Var2 = this.x;
                if (z) {
                }
                String p2 = klc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                }
                str = null;
                z2 = false;
                if (z2) {
                }
                p2 = null;
                if (str != null) {
                }
                cq6 cq6Var22 = (cq6) view;
                cq6Var22.setTag(Integer.valueOf(i));
                cq6Var22.setCustomImageVisible(zj5Var2.V1.contains(Long.valueOf(X1.id)));
                cq6Var22.c(X1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        zj5 zj5Var22 = this.x;
        if (z) {
        }
        String p22 = klc.p(X1);
        size = arrayList2.size();
        if (size != 0) {
        }
        str = null;
        z2 = false;
        if (z2) {
        }
        p22 = null;
        if (str != null) {
        }
        cq6 cq6Var222 = (cq6) view;
        cq6Var222.setTag(Integer.valueOf(i));
        cq6Var222.setCustomImageVisible(zj5Var22.V1.contains(Long.valueOf(X1.id)));
        cq6Var222.c(X1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, sb5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        cq6 cq6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? sb5Var = new sb5(context, null);
                xyb.h(vxb.Sg, null, sb5Var);
                sb5Var.setTextColor(vxb.zh);
                cq6Var = sb5Var;
            } else if (i != 2) {
                cq6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new ng9(-1, bm.M(56.0f)));
                cq6Var = view;
            }
        } else {
            cq6 cq6Var2 = new cq6(this.c, 2, 2, false, null);
            cq6Var2.setCustomRightImage(R.drawable.msg_invited);
            cq6Var2.setNameColor(vxb.v0(null, vxb.Wg, false));
            int v0 = vxb.v0(null, vxb.Ug, false);
            int v02 = vxb.v0(null, vxb.Yg, false);
            cq6Var2.P = true;
            cq6Var2.I = v0;
            cq6Var2.J = v02;
            cq6Var2.setDividerColor(vxb.ch);
            cq6Var = cq6Var2;
        }
        return new kf9(cq6Var);
    }
}
