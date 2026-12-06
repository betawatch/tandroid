// default package

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x81 extends n81 {
    public final /* synthetic */ a91 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x81(a91 a91Var) {
        super(a91Var, 3);
        this.n = a91Var;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        r81 r81Var = (r81) ef9Var.a;
        cma cmaVar = (cma) r81Var.b.getChildAt(0);
        g81 g81Var = ((t81) this.e.get(i)).d;
        boolean z = g81Var == r81Var.getTag();
        boolean z2 = i != this.e.size() - 1;
        r81Var.setTag(g81Var);
        a91 a91Var = this.n;
        k97 k97Var = g81Var.f;
        if (k97Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            long e = uic.h(a91Var.e.getCurrentAccount()).e();
            tL_peerUser.user_id = e;
            peer.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = g81Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = g81Var.b;
            String E = df4.E(g81Var.a);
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
            document2.size = g81Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (g81Var.e == null) {
                st5 st5Var = new st5();
                g81Var.e = st5Var;
                st5Var.b = true;
                Utilities.e.b(new xv0(a91Var, g81Var, tL_documentAttributeAudio, (byte) 11));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = g81Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            k97 k97Var2 = new k97(a91Var.e.getCurrentAccount(), tL_message, false, false);
            g81Var.f = k97Var2;
            k97Var2.z0 = true;
            k97Var = k97Var2;
        }
        cmaVar.f(k97Var, z2);
        boolean z3 = g81Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            cmaVar.h0 = !z3 ? 1.0f : 0.0f;
        }
        if (cmaVar.g0 != z4) {
            cmaVar.g0 = z4;
            cmaVar.invalidate();
        }
        r81Var.d = z2;
        r81Var.c.setText(ul.j0(g81Var.c, false, false));
        r81Var.a.a(this.n.h.j.contains(g81Var), z);
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        r81 r81Var = new r81(this, viewGroup.getContext(), (byte) 1);
        r81Var.e = (byte) 3;
        w81 w81Var = new w81(this, viewGroup.getContext(), r81Var);
        w81Var.setCheckForButtonPress(true);
        r81Var.b.addView(w81Var);
        return new md9(r81Var);
    }
}
