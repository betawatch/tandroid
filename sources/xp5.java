// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xp5 extends to9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ef5 f;
    public String h;
    public int n;
    public final /* synthetic */ yp5 r;

    public xp5(yp5 yp5Var, Context context) {
        this.r = yp5Var;
        this.c = context;
        C(true);
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        return d(vp9Var.b()) == 0;
    }

    public final void E(String str) {
        yp5 yp5Var = this.r;
        if (yp5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            uo9 uo9Var = yp5Var.d;
            if (isEmpty) {
                uo9Var.setBackground(null);
            } else {
                n9c.h(l8c.X5, yp5Var.getResourceProvider(), uo9Var);
            }
        }
        if (this.n != 0) {
            yp5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        ef5 ef5Var = this.f;
        if (ef5Var != null) {
            cn.r(ef5Var);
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
        omb ombVar = yp5Var.b;
        if (isEmpty2) {
            ombVar.setVisibility(8);
            yp5Var.b.e(false, true);
            return;
        }
        int visibility = ombVar.getVisibility();
        omb ombVar2 = yp5Var.b;
        if (visibility != 0) {
            ombVar2.setVisibility(0);
            yp5Var.b.e(true, false);
        } else {
            ombVar2.e(true, true);
        }
        ef5 ef5Var2 = new ef5(this, str, (byte) 11);
        this.f = ef5Var2;
        cn.h3(ef5Var2, 300L);
    }

    @Override // zo9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // zo9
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

    @Override // zo9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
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
        gnb gnbVar = (gnb) vp9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        gnbVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        yp5 yp5Var = this.r;
        h8c resourceProvider = yp5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new fx4(l8c.k6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            gnbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new fx4(l8c.k6, resourceProvider), length, lowerCase.length() + length, 0);
            gnbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = yp5Var.r;
        gnbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : yp5Var.k0(yp5Var.w) != null ? yp5Var.k0(yp5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        gnb gnbVar;
        if (i != 0) {
            int i2 = l8c.v6;
            yp5 yp5Var = this.r;
            xr5 xr5Var = new xr5(this.c, i2, 21, 0, 0, false, false, yp5Var.getResourceProvider());
            xr5Var.setText(xo6.M0(yp5Var.R ? 2131752042 : 2131752041, null));
            gnbVar = xr5Var;
        } else {
            gnb gnbVar2 = new gnb(this.c, 3);
            n9c.h(l8c.X5, null, gnbVar2);
            gnbVar = gnbVar2;
        }
        gnbVar.setLayoutParams(new hp9(-1, -2));
        return new eo9(gnbVar);
    }
}
