// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vj5 extends cg9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public rj5 f;
    public String h;
    public int n;
    public final /* synthetic */ wj5 r;

    public vj5(wj5 wj5Var, Context context) {
        this.r = wj5Var;
        this.c = context;
        C(true);
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        return d(eh9Var.b()) == 0;
    }

    public final void E(String str) {
        wj5 wj5Var = this.r;
        if (wj5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            dg9 dg9Var = wj5Var.d;
            if (isEmpty) {
                dg9Var.setBackground(null);
            } else {
                ezb.h(cyb.X5, wj5Var.getResourceProvider(), dg9Var);
            }
        }
        if (this.n != 0) {
            wj5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        rj5 rj5Var = this.f;
        if (rj5Var != null) {
            bm.r(rj5Var);
            this.f = null;
        }
        this.h = null;
        int b = b();
        if (b > 0) {
            this.d.clear();
            this.e.clear();
            q(0, b);
        }
        boolean isEmpty2 = TextUtils.isEmpty(str);
        wcb wcbVar = wj5Var.b;
        if (isEmpty2) {
            wcbVar.setVisibility(8);
            wj5Var.b.e(false, true);
            return;
        }
        int visibility = wcbVar.getVisibility();
        wcb wcbVar2 = wj5Var.b;
        if (visibility != 0) {
            wcbVar2.setVisibility(0);
            wj5Var.b.e(true, false);
        } else {
            wcbVar2.e(true, true);
        }
        rj5 rj5Var2 = new rj5(this, str, (byte) 2);
        this.f = rj5Var2;
        bm.g3(rj5Var2, 300L);
    }

    @Override // ig9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // ig9
    public final long c(int i) {
        if (d(i) != 0) {
            return -1L;
        }
        ArrayList arrayList = i > this.d.size() ? this.e : this.d;
        if (i > this.d.size()) {
            i = (i - this.d.size()) - 1;
        }
        return ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).set.id;
    }

    @Override // ig9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        ArrayList arrayList;
        if (d(i) != 0) {
            return;
        }
        boolean z = i > this.d.size();
        if (z) {
            arrayList = this.e;
            i = (i - this.d.size()) - 1;
        } else {
            arrayList = this.d;
        }
        ndb ndbVar = (ndb) eh9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        ndbVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        wj5 wj5Var = this.r;
        yxb resourceProvider = wj5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new es4(cyb.k6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            ndbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new es4(cyb.k6, resourceProvider), length, lowerCase.length() + length, 0);
            ndbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = wj5Var.r;
        ndbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : wj5Var.e0(wj5Var.w) != null ? wj5Var.e0(wj5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        ndb ndbVar;
        if (i != 0) {
            int i2 = cyb.v6;
            wj5 wj5Var = this.r;
            vl5 vl5Var = new vl5(this.c, i2, 21, 0, 0, false, false, wj5Var.getResourceProvider());
            vl5Var.setText(hi6.M0(wj5Var.O ? 2131752078 : 2131752077, null));
            ndbVar = vl5Var;
        } else {
            ndb ndbVar2 = new ndb(this.c, 3);
            ezb.h(cyb.X5, null, ndbVar2);
            ndbVar = ndbVar2;
        }
        ndbVar.setLayoutParams(new qg9(-1, -2));
        return new nf9(ndbVar);
    }
}
