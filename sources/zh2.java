// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zh2 extends gf9 {
    public final /* synthetic */ ai2 E;
    public final Context c;
    public final p3a h;
    public yh2 n;
    public boolean s;
    public int w;
    public int x;
    public int y;
    public ArrayList d = new ArrayList();
    public wn6 e = new wn6();
    public ArrayList f = new ArrayList();
    public int r = 0;

    public zh2(ai2 ai2Var, Context context) {
        this.E = ai2Var;
        this.c = context;
        p3a p3aVar = new p3a(true);
        this.h = p3aVar;
        p3aVar.a = new xh2(this);
    }

    @Override // mf9
    public final void A(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof jp6) {
            ((jp6) view).a();
        }
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f != 1;
    }

    public final TLObject E(int i) {
        p3a p3aVar = this.h;
        ArrayList arrayList = p3aVar.e;
        ArrayList arrayList2 = p3aVar.g;
        int size = arrayList2.size();
        if (size != 0) {
            int i2 = size + 1;
            if (i2 > i) {
                if (i != 0) {
                    return (TLObject) arrayList2.get(i - 1);
                }
                return null;
            }
            i -= i2;
        }
        int size2 = this.d.size();
        if (size2 != 0) {
            int i3 = size2 + 1;
            if (i3 > i) {
                if (i != 0) {
                    return (TLObject) this.d.get(i - 1);
                }
                return null;
            }
            i -= i3;
        }
        int size3 = arrayList.size();
        if (size3 == 0 || size3 + 1 <= i || i == 0) {
            return null;
        }
        return (TLObject) arrayList.get(i - 1);
    }

    public final void F(String str) {
        if (this.n != null) {
            Utilities.g.a(this.n);
            this.n = null;
        }
        this.d.clear();
        this.e.b();
        this.f.clear();
        this.h.f(null, null);
        p3a p3aVar = this.h;
        ai2 ai2Var = this.E;
        byte b = 0;
        p3aVar.g(null, ai2Var.O != 0, false, true, false, we2.T(ai2Var.n) ? this.E.N : 0L, false, this.E.O, 0);
        f();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.s = true;
        this.E.b.e(true, true);
        dr3 dr3Var = Utilities.g;
        yh2 yh2Var = new yh2(this, str, b);
        this.n = yh2Var;
        dr3Var.c(yh2Var, 300L);
    }

    @Override // mf9
    public final int b() {
        return this.r;
    }

    @Override // mf9
    public final int d(int i) {
        return (i == this.y || i == this.w || i == this.x) ? 1 : 0;
    }

    @Override // mf9
    public final void f() {
        cv cvVar;
        this.r = 0;
        p3a p3aVar = this.h;
        int size = p3aVar.g.size();
        if (size != 0) {
            this.w = 0;
            this.r = size + 1 + this.r;
        } else {
            this.w = -1;
        }
        int size2 = this.d.size();
        if (size2 != 0) {
            int i = this.r;
            this.x = i;
            this.r = size2 + 1 + i;
        } else {
            this.x = -1;
        }
        int size3 = p3aVar.e.size();
        if (size3 != 0) {
            int i2 = this.r;
            this.y = i2;
            this.r = size3 + 1 + i2;
        } else {
            this.y = -1;
        }
        ai2 ai2Var = this.E;
        if (ai2Var.o1 && (cvVar = ai2Var.c) != null) {
            mf9 adapter = cvVar.getAdapter();
            zh2 zh2Var = ai2Var.e;
            if (adapter != zh2Var) {
                cv cvVar2 = ai2Var.c;
                cvVar2.X1 = true;
                cvVar2.Y1 = false;
                cvVar2.setAdapter(zh2Var);
                ai2Var.c.setFastScrollVisible(false);
                ai2Var.c.setVerticalScrollBarEnabled(true);
            }
        }
        super.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0146 A[Catch: Exception -> 0x015e, TryCatch #0 {Exception -> 0x015e, blocks: (B:69:0x0135, B:71:0x0146, B:73:0x014c, B:74:0x0151, B:76:0x014f), top: B:68:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0165 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0112  */
    /* JADX WARN: Type inference failed for: r14v2, types: [android.view.View, jp6] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v7, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        String str;
        TLObject tLObject;
        int size;
        String str2;
        boolean z;
        CharSequence charSequence;
        boolean z2;
        int i2;
        ?? r15;
        int B1;
        int size2;
        String str3;
        int B12;
        int size3;
        int i3;
        int i4 = ig9Var.f;
        View view = ig9Var.a;
        ai2 ai2Var = this.E;
        if (i4 != 0) {
            if (i4 == 1) {
                bb5 bb5Var = (bb5) view;
                if (i != this.w) {
                    if (i == this.y) {
                        bb5Var.setText(kh6.M0(2131749290, null));
                        return;
                    } else {
                        if (i == this.x) {
                            bb5Var.setText(kh6.M0(2131751738, null));
                            return;
                        }
                        return;
                    }
                }
                int i5 = ai2Var.O;
                if (i5 == 0) {
                    bb5Var.setText(kh6.M0(2131752418, null));
                    return;
                }
                if (i5 == 3) {
                    bb5Var.setText(kh6.M0(2131752267, null));
                    return;
                } else if (ai2Var.s) {
                    bb5Var.setText(kh6.M0(2131752248, null));
                    return;
                } else {
                    bb5Var.setText(kh6.M0(2131752342, null));
                    return;
                }
            }
            return;
        }
        TLObject E = E(i);
        boolean z3 = E instanceof TLRPC.User;
        TLObject tLObject2 = E;
        if (!z3) {
            if (E instanceof TLRPC.ChannelParticipant) {
                long C1 = pa7.C1(((TLRPC.ChannelParticipant) E).peer);
                if (C1 >= 0) {
                    TLRPC.User X1 = ai2Var.getMessagesController().X1(Long.valueOf(C1));
                    tLObject2 = X1;
                    if (X1 != null) {
                        str = bkc.p(X1);
                        tLObject = X1;
                    }
                } else {
                    TLRPC.Chat M0 = ai2Var.getMessagesController().M0(Long.valueOf(-C1));
                    tLObject2 = M0;
                    if (M0 != null) {
                        str = we2.K(M0, false);
                        tLObject = M0;
                    }
                }
                p3a p3aVar = this.h;
                size = p3aVar.g.size();
                if (size != 0) {
                    int i6 = size + 1;
                    if (i6 > i) {
                        str2 = p3aVar.n;
                        z = true;
                        if (!z && (size3 = this.d.size()) != 0) {
                            i3 = size3 + 1;
                            if (i3 <= i) {
                                charSequence = (CharSequence) this.f.get(i - 1);
                                if (charSequence != null && !TextUtils.isEmpty(str)) {
                                    if (charSequence.toString().startsWith("@" + str)) {
                                        i2 = i;
                                        z2 = true;
                                        r15 = 0;
                                        if (!z2 && str != null && (size2 = p3aVar.e.size()) != 0 && size2 + 1 > i2) {
                                            str3 = p3aVar.c;
                                            if (str3.startsWith("@")) {
                                                str3 = str3.substring(1);
                                            }
                                            try {
                                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                                spannableStringBuilder.append((CharSequence) "@");
                                                spannableStringBuilder.append((CharSequence) str);
                                                B12 = bm.B1(str, str3);
                                                if (B12 != -1) {
                                                    int length = str3.length();
                                                    if (B12 == 0) {
                                                        length++;
                                                    } else {
                                                        B12++;
                                                    }
                                                    spannableStringBuilder.setSpan(new rr4(nwb.q6, null), B12, length + B12, 33);
                                                }
                                                charSequence = spannableStringBuilder;
                                            } catch (Exception e) {
                                                mf4.g(e, true);
                                                charSequence = str;
                                            }
                                        }
                                        if (str2 != null && str != null) {
                                            r15 = new SpannableStringBuilder(str);
                                            B1 = bm.B1(str, str2);
                                            if (B1 != -1) {
                                                r15.setSpan(new rr4(nwb.q6, null), B1, str2.length() + B1, 33);
                                            }
                                        }
                                        ?? r14 = (jp6) view;
                                        r14.setTag(Integer.valueOf(i2));
                                        r14.c(tLObject, r15, charSequence, false);
                                    }
                                }
                                i2 = i;
                                z2 = true;
                                r15 = charSequence;
                                charSequence = null;
                                if (!z2) {
                                    str3 = p3aVar.c;
                                    if (str3.startsWith("@")) {
                                    }
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                                    spannableStringBuilder2.append((CharSequence) "@");
                                    spannableStringBuilder2.append((CharSequence) str);
                                    B12 = bm.B1(str, str3);
                                    if (B12 != -1) {
                                    }
                                    charSequence = spannableStringBuilder2;
                                }
                                if (str2 != null) {
                                    r15 = new SpannableStringBuilder(str);
                                    B1 = bm.B1(str, str2);
                                    if (B1 != -1) {
                                    }
                                }
                                ?? r142 = (jp6) view;
                                r142.setTag(Integer.valueOf(i2));
                                r142.c(tLObject, r15, charSequence, false);
                            }
                            i -= i3;
                        }
                        charSequence = null;
                        z2 = z;
                        i2 = i;
                        r15 = 0;
                        if (!z2) {
                        }
                        if (str2 != null) {
                        }
                        ?? r1422 = (jp6) view;
                        r1422.setTag(Integer.valueOf(i2));
                        r1422.c(tLObject, r15, charSequence, false);
                    }
                    i -= i6;
                }
                str2 = null;
                z = false;
                if (!z) {
                    i3 = size3 + 1;
                    if (i3 <= i) {
                    }
                }
                charSequence = null;
                z2 = z;
                i2 = i;
                r15 = 0;
                if (!z2) {
                }
                if (str2 != null) {
                }
                ?? r14222 = (jp6) view;
                r14222.setTag(Integer.valueOf(i2));
                r14222.c(tLObject, r15, charSequence, false);
            }
            if (!(E instanceof TLRPC.ChatParticipant)) {
                return;
            } else {
                tLObject2 = ai2Var.getMessagesController().X1(Long.valueOf(((TLRPC.ChatParticipant) E).user_id));
            }
        }
        str = null;
        tLObject = tLObject2;
        p3a p3aVar2 = this.h;
        size = p3aVar2.g.size();
        if (size != 0) {
        }
        str2 = null;
        z = false;
        if (!z) {
        }
        charSequence = null;
        z2 = z;
        i2 = i;
        r15 = 0;
        if (!z2) {
        }
        if (str2 != null) {
        }
        ?? r142222 = (jp6) view;
        r142222.setTag(Integer.valueOf(i2));
        r142222.c(tLObject, r15, charSequence, false);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        iwb iwbVar;
        ai2 ai2Var = this.E;
        if (i != 0) {
            iwbVar = ((e) ai2Var).resourceProvider;
            view = new bb5(26, iwbVar, this.c);
            view.setBackground(null);
        } else {
            jp6 jp6Var = new jp6(this.c, 2, 2, ai2Var.e1 == 0, null);
            jp6Var.H = true;
            jp6Var.setDelegate(new xh2(this));
            view = jp6Var;
        }
        return new re9(view);
    }
}
