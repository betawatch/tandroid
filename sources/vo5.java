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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vo5 extends an9 {
    public final Context c;
    public final ica d;
    public to5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final /* synthetic */ wo5 x;

    public vo5(wo5 wo5Var, Context context) {
        this.x = wo5Var;
        this.c = context;
        ica icaVar = new ica(true);
        this.d = icaVar;
        icaVar.a = new uo5(this);
    }

    @Override // gn9
    public final void A(co9 co9Var) {
        View view = co9Var.a;
        if (view instanceof ov6) {
            ((ov6) view).a();
        }
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        View view = co9Var.a;
        return !((view instanceof ov6) && this.x.Y1.contains(Long.valueOf(((ov6) view).getUserId()))) && co9Var.f == 0;
    }

    @Override // gn9
    public final int b() {
        return this.f;
    }

    @Override // gn9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        return (i == this.w || i == this.s) ? 1 : 0;
    }

    @Override // gn9
    public final void f() {
        this.f = 1;
        ica icaVar = this.d;
        int size = icaVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = icaVar.e.size();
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
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        TLObject tLObject;
        boolean z;
        TLRPC.User X1;
        int size;
        String str;
        boolean z2;
        int size2;
        ica icaVar = this.d;
        ArrayList arrayList = icaVar.e;
        ArrayList arrayList2 = icaVar.g;
        int i2 = co9Var.f;
        View view = co9Var.a;
        SpannableStringBuilder spannableStringBuilder = null;
        if (i2 != 0) {
            if (i2 == 1) {
                og5 og5Var = (og5) view;
                if (i == this.s) {
                    og5Var.setText(on6.M0(2131752343, null));
                    return;
                } else {
                    if (i == this.w) {
                        og5Var.setText(on6.M0(2131749237, null));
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
                wo5 wo5Var = this.x;
                if (z) {
                    X1 = (TLRPC.User) tLObject;
                } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                    X1 = ep7.s1(wo5Var.a).X1(Long.valueOf(ug7.C1(((TLRPC.ChannelParticipant) tLObject).peer)));
                } else if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                    return;
                } else {
                    X1 = ep7.s1(wo5Var.a).X1(Long.valueOf(((TLRPC.ChatParticipant) tLObject).user_id));
                }
                String p = muc.p(X1);
                size = arrayList2.size();
                if (size != 0) {
                    int i4 = size + 1;
                    if (i4 > i) {
                        str = icaVar.n;
                        z2 = true;
                        if (!z2 || p == null || (size2 = arrayList.size()) == 0 || size2 + 1 <= i) {
                            p = null;
                        } else {
                            String str2 = icaVar.c;
                            if (str2.startsWith("@")) {
                                str2 = str2.substring(1);
                            }
                            try {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                spannableStringBuilder2.append((CharSequence) "@");
                                spannableStringBuilder2.append((CharSequence) p);
                                int B1 = cm.B1(p, str2);
                                if (B1 != -1) {
                                    int length = str2.length();
                                    if (B1 == 0) {
                                        length++;
                                    } else {
                                        B1++;
                                    }
                                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(j6c.v0(null, j6c.Yg, false)), B1, length + B1, 33);
                                }
                                p = spannableStringBuilder2;
                            } catch (Exception e) {
                                pj4.g(e, true);
                            }
                        }
                        if (str != null) {
                            String r = muc.r(X1);
                            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(r);
                            int B12 = cm.B1(r, str);
                            if (B12 != -1) {
                                spannableStringBuilder3.setSpan(new ForegroundColorSpan(j6c.v0(null, j6c.Yg, false)), B12, str.length() + B12, 33);
                            }
                            spannableStringBuilder = spannableStringBuilder3;
                        }
                        ov6 ov6Var = (ov6) view;
                        ov6Var.setTag(Integer.valueOf(i));
                        ov6Var.setCustomImageVisible(wo5Var.Y1.contains(Long.valueOf(X1.id)));
                        ov6Var.c(X1, spannableStringBuilder, p, false);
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
                ov6 ov6Var2 = (ov6) view;
                ov6Var2.setTag(Integer.valueOf(i));
                ov6Var2.setCustomImageVisible(wo5Var.Y1.contains(Long.valueOf(X1.id)));
                ov6Var2.c(X1, spannableStringBuilder, p, false);
            }
        }
        int i5 = this.w;
        if (i5 >= 0 && i > i5) {
            if (i < arrayList.size() + i5 + 1) {
                tLObject = (TLObject) arrayList.get((i - this.w) - 1);
                z = tLObject instanceof TLRPC.User;
                wo5 wo5Var2 = this.x;
                if (z) {
                }
                String p2 = muc.p(X1);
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
                ov6 ov6Var22 = (ov6) view;
                ov6Var22.setTag(Integer.valueOf(i));
                ov6Var22.setCustomImageVisible(wo5Var2.Y1.contains(Long.valueOf(X1.id)));
                ov6Var22.c(X1, spannableStringBuilder, p2, false);
            }
        }
        tLObject = null;
        z = tLObject instanceof TLRPC.User;
        wo5 wo5Var22 = this.x;
        if (z) {
        }
        String p22 = muc.p(X1);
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
        ov6 ov6Var222 = (ov6) view;
        ov6Var222.setTag(Integer.valueOf(i));
        ov6Var222.setCustomImageVisible(wo5Var22.Y1.contains(Long.valueOf(X1.id)));
        ov6Var222.c(X1, spannableStringBuilder, p22, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.view.View, og5] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.view.View] */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        ov6 ov6Var;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                ?? og5Var = new og5(context, null);
                m7c.h(j6c.Sg, null, og5Var);
                og5Var.setTextColor(j6c.zh);
                ov6Var = og5Var;
            } else if (i != 2) {
                ov6Var = new View(context);
            } else {
                ?? view = new View(context);
                view.setLayoutParams(new on9(-1, cm.M(56.0f)));
                ov6Var = view;
            }
        } else {
            ov6 ov6Var2 = new ov6(this.c, 2, 2, false, null);
            ov6Var2.setCustomRightImage(R.drawable.msg_invited);
            ov6Var2.setNameColor(j6c.v0(null, j6c.Wg, false));
            int v0 = j6c.v0(null, j6c.Ug, false);
            int v02 = j6c.v0(null, j6c.Yg, false);
            ov6Var2.S = true;
            ov6Var2.L = v0;
            ov6Var2.M = v02;
            ov6Var2.setDividerColor(j6c.ch);
            ov6Var = ov6Var2;
        }
        return new lm9(ov6Var);
    }
}
