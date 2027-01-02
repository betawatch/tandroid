// default package

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v81 extends l81 {
    public final /* synthetic */ y81 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v81(y81 y81Var) {
        super(y81Var, 3);
        this.n = y81Var;
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        p81 p81Var = (p81) z89Var.a;
        wda wdaVar = (wda) p81Var.b.getChildAt(0);
        e81 e81Var = ((r81) this.e.get(i)).d;
        boolean z = e81Var == p81Var.getTag();
        boolean z2 = i != this.e.size() - 1;
        p81Var.setTag(e81Var);
        y81 y81Var = this.n;
        n57 n57Var = e81Var.f;
        if (n57Var == null) {
            lgc lgcVar = new lgc();
            lgcVar.out = true;
            lgcVar.id = i;
            lgcVar.peer_id = new umc();
            umc umcVar = new umc();
            lgcVar.from_id = umcVar;
            ylc ylcVar = lgcVar.peer_id;
            long e = yhf.h(y81Var.e.getCurrentAccount()).e();
            umcVar.user_id = e;
            ylcVar.user_id = e;
            lgcVar.date = (int) (System.currentTimeMillis() / 1000);
            lgcVar.message = "";
            lgcVar.attachPath = e81Var.a.getPath();
            kec kecVar = new kec();
            lgcVar.media = kecVar;
            kecVar.flags |= 3;
            kecVar.document = new rsb();
            lgcVar.flags |= 768;
            lgcVar.dialog_id = e81Var.b;
            String F = sc4.F(e81Var.a);
            dsb dsbVar = lgcVar.media.document;
            dsbVar.id = 0L;
            dsbVar.access_hash = 0L;
            dsbVar.file_reference = new byte[0];
            dsbVar.date = lgcVar.date;
            if (F.length() <= 0) {
                F = "mp3";
            }
            dsbVar.mime_type = "audio/".concat(F);
            dsb dsbVar2 = lgcVar.media.document;
            dsbVar2.size = e81Var.c;
            dsbVar2.dc_id = 0;
            gsb gsbVar = new gsb();
            if (e81Var.e == null) {
                tq5 tq5Var = new tq5();
                e81Var.e = tq5Var;
                tq5Var.b = true;
                Utilities.e.b(new vv0(y81Var, e81Var, gsbVar, (byte) 11));
            }
            gsbVar.flags |= 3;
            lgcVar.media.document.attributes.add(gsbVar);
            jsb jsbVar = new jsb();
            jsbVar.file_name = e81Var.a.getName();
            lgcVar.media.document.attributes.add(jsbVar);
            n57 n57Var2 = new n57(y81Var.e.getCurrentAccount(), lgcVar, false, false);
            e81Var.f = n57Var2;
            n57Var2.z0 = true;
            n57Var = n57Var2;
        }
        wdaVar.g(n57Var, z2);
        boolean z3 = e81Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            wdaVar.k0 = !z3 ? 1.0f : 0.0f;
        }
        if (wdaVar.j0 != z4) {
            wdaVar.j0 = z4;
            wdaVar.invalidate();
        }
        p81Var.d = z2;
        p81Var.c.setText(pm.j0(e81Var.c, false, false));
        p81Var.a.a(this.n.h.j.contains(e81Var), z);
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        p81 p81Var = new p81(this, viewGroup.getContext(), (byte) 1);
        p81Var.e = (byte) 3;
        u81 u81Var = new u81(this, viewGroup.getContext(), p81Var);
        u81Var.setCheckForButtonPress(true);
        p81Var.b.addView(u81Var);
        return new k79(p81Var);
    }
}
