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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yp5 extends tn9 {
    public final Context c;
    public final wca d;
    public wp5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ zp5 x;

    public yp5(zp5 zp5Var, Context context) {
        this.x = zp5Var;
        this.c = context;
        wca wcaVar = new wca(true);
        this.d = wcaVar;
        wcaVar.a = new xp5(this);
    }

    @Override // zn9
    public final void A(vo9 vo9Var) {
        View view = vo9Var.a;
        if (view instanceof ww6) {
            ((ww6) view).a();
        }
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        View view = vo9Var.a;
        return !((view instanceof ww6) && this.x.Y1.contains(Long.valueOf(((ww6) view).getUserId()))) && vo9Var.f == 0;
    }

    @Override // zn9
    public final int b() {
        return this.f;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // zn9
    public final void f() {
        this.f = 1;
        wca wcaVar = this.d;
        int size = wcaVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = wcaVar.e.size();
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
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User b2;
        int size;
        String str;
        boolean z2;
        int size2;
        wca wcaVar = this.d;
        ArrayList arrayList = wcaVar.e;
        ArrayList arrayList2 = wcaVar.g;
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                rh5 rh5Var = (rh5) view;
                if (i == this.s) {
                    rh5Var.setText(uo6.M0(2131752308, null));
                    return;
                } else {
                    if (i == this.w) {
                        rh5Var.setText(uo6.M0(2131749194, null));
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
                zp5 zp5Var = this.x;
                if (z) {
                    b2 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    b2 = cq7.w1(zp5Var.a).b2(Long.valueOf(qh7.F1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    b2 = cq7.w1(zp5Var.a).b2(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = lvc.p(b2);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = wcaVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = wcaVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int C1 = cn.C1(p, str2);
                                if (C1 != -1) {
                                    int length = str2.length();
                                    if (C1 == 0) {
                                        length++;
                                    } else {
                                        C1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(d7c.v0(null, d7c.Yg, false)), C1, length + C1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                rk4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = lvc.r(b2);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int C12 = cn.C1(r, str);
                            if (C12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(d7c.v0(null, d7c.Yg, false)), C12, str.length() + C12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        ww6 ww6Var = (ww6) view;
                        ww6Var.setTag(Integer.valueOf(i));
                        ww6Var.setCustomImageVisible(zp5Var.Y1.contains(Long.valueOf(b2.id)));
                        ww6Var.c(b2, spannableStringBuilder, p, false);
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
                ww6 ww6Var2 = (ww6) view;
                ww6Var2.setTag(Integer.valueOf(i));
                ww6Var2.setCustomImageVisible(zp5Var.Y1.contains(Long.valueOf(b2.id)));
                ww6Var2.c(b2, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                zp5 zp5Var2 = this.x;
                if (z) {
                }
                String p2 = lvc.p(b2);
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
                ww6 ww6Var22 = (ww6) view;
                ww6Var22.setTag(Integer.valueOf(i));
                ww6Var22.setCustomImageVisible(zp5Var2.Y1.contains(Long.valueOf(b2.id)));
                ww6Var22.c(b2, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        zp5 zp5Var22 = this.x;
        if (z) {
        }
        String p22 = lvc.p(b2);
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
        ww6 ww6Var222 = (ww6) view;
        ww6Var222.setTag(Integer.valueOf(i));
        ww6Var222.setCustomImageVisible(zp5Var22.Y1.contains(Long.valueOf(b2.id)));
        ww6Var222.c(b2, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, rh5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        ww6 ww6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? rh5Var = new rh5(context, null);
                f8c.h(d7c.Sg, null, rh5Var);
                rh5Var.setTextColor(d7c.zh);
                ww6Var = rh5Var;
            } else if (i != 2) {
                ww6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new ho9(-1, cn.M(56.0f)));
                ww6Var = view;
            }
        } else {
            ww6 ww6Var2 = new ww6(2, 2, null, this.c, false);
            ww6Var2.setCustomRightImage(R.drawable.msg_invited);
            ww6Var2.setNameColor(d7c.v0(null, d7c.Wg, false));
            int v0 = d7c.v0(null, d7c.Ug, false);
            int v02 = d7c.v0(null, d7c.Yg, false);
            ww6Var2.S = true;
            ww6Var2.L = v0;
            ww6Var2.M = v02;
            ww6Var2.setDividerColor(d7c.ch);
            ww6Var = ww6Var2;
        }
        return new en9(ww6Var);
    }
}
