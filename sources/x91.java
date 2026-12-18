// default package

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x91 extends m91 {
    public final /* synthetic */ aa1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x91(aa1 aa1Var) {
        super(aa1Var, 3);
        this.n = aa1Var;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
        r91 r91Var = (r91) co9Var.a;
        fwa fwaVar = (fwa) r91Var.b.getChildAt(0);
        f91 f91Var = ((t91) this.e.get(i)).d;
        boolean z = f91Var == r91Var.getTag();
        boolean z2 = i != this.e.size() - 1;
        r91Var.setTag(f91Var);
        aa1 aa1Var = this.n;
        ug7 ug7Var = f91Var.f;
        if (ug7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            long e = ztc.h(aa1Var.e.getCurrentAccount()).e();
            tL_peerUser.user_id = e;
            peer.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = f91Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = f91Var.b;
            String E = kj4.E(f91Var.a);
            TLRPC.Document document = tL_message.media.document;
            document.id = 0L;
            document.access_hash = 0L;
            document.file_reference = new byte[0];
            document.date = tL_message.date;
            if (E.length() <= 0) {
                E = "mp3";
            }
            document.mime_type = "audio/".concat(E);
            TLRPC.Document document2 = tL_message.media.document;
            document2.size = f91Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (f91Var.e == null) {
                q06 q06Var = new q06();
                f91Var.e = q06Var;
                q06Var.b = true;
                Utilities.e.b(new lx0(aa1Var, f91Var, tL_documentAttributeAudio, (byte) 10));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = f91Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            ug7 ug7Var2 = new ug7(aa1Var.e.getCurrentAccount(), tL_message, false, false);
            f91Var.f = ug7Var2;
            ug7Var2.z0 = true;
            ug7Var = ug7Var2;
        }
        fwaVar.f(ug7Var, z2);
        boolean z3 = f91Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            fwaVar.k0 = !z3 ? 1.0f : 0.0f;
        }
        if (fwaVar.j0 != z4) {
            fwaVar.j0 = z4;
            fwaVar.invalidate();
        }
        r91Var.d = z2;
        r91Var.c.setText(cm.j0(f91Var.c, false, false));
        r91Var.a.a(this.n.h.j.contains(f91Var), z);
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        r91 r91Var = new r91(this, viewGroup.getContext(), (byte) 1);
        r91Var.e = (byte) 3;
        w91 w91Var = new w91(this, viewGroup.getContext(), r91Var);
        w91Var.setCheckForButtonPress(true);
        r91Var.b.addView(w91Var);
        return new lm9(r91Var);
    }
}
