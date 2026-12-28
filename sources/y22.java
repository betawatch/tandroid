// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y22 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f32 b;
    public final /* synthetic */ gj7 c;
    public final /* synthetic */ int d;

    public /* synthetic */ y22(f32 f32Var, gj7 gj7Var, int i, byte b) {
        this.a = b;
        this.b = f32Var;
        this.c = gj7Var;
        this.d = i;
    }

    @Override // w7f
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2;
        byte b = this.a;
        boolean z = false;
        int i = this.d;
        gj7 gj7Var = this.c;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                f32Var.s0 = -1;
                f32Var.B0 = false;
                if (kadVar != null) {
                    gj7Var.q4(kadVar.users, false);
                    ArrayList<frb> arrayList = kadVar.results;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        frb frbVar = arrayList.get(i2);
                        i2++;
                        frb frbVar2 = frbVar;
                        if (frbVar2 instanceof grb) {
                            grb grbVar = (grb) frbVar2;
                            if (grbVar.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i3 = f32Var.A0;
                                f32Var.A0 = i3 - 1;
                                tL_message.id = i3;
                                tL_message.peer_id = new tic();
                                tic ticVar = new tic();
                                tL_message.from_id = ticVar;
                                cic cicVar = tL_message.peer_id;
                                long e = b6f.h(i).e();
                                ticVar.user_id = e;
                                cicVar.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = grbVar.document;
                                tL_message.flags |= 768;
                                mu6 mu6Var = new mu6();
                                xa7 xa7Var = new xa7(i, tL_message, false, true);
                                mu6Var.e = xa7Var;
                                TLRPC.Document I0 = xa7Var.I0();
                                if (I0 != null) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= I0.attributes.size()) {
                                            tL_documentAttributeAudio = null;
                                        } else if (I0.attributes.get(i4) instanceof TLRPC.TL_documentAttributeAudio) {
                                            tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) I0.attributes.get(i4);
                                        } else {
                                            i4++;
                                        }
                                    }
                                    if (tL_documentAttributeAudio != null) {
                                        mu6Var.a = tL_documentAttributeAudio.performer;
                                        mu6Var.b = tL_documentAttributeAudio.title;
                                        mu6Var.c = (int) tL_documentAttributeAudio.duration;
                                        f32Var.e0.add(mu6Var);
                                    }
                                }
                            }
                        }
                    }
                    f32Var.z0 = kadVar.next_offset;
                    f32Var.v0 = !TextUtils.isEmpty(r13);
                    f32Var.h0();
                    break;
                }
                break;
            default:
                pcd pcdVar = (pcd) obj;
                ArrayList arrayList2 = f32Var.d0;
                f32Var.m0 = -1;
                f32Var.o0 = false;
                if (pcdVar != null) {
                    gj7Var.q4(pcdVar.users, false);
                    gj7Var.j4(pcdVar.chats, false);
                    ArrayList<TLRPC.Message> arrayList3 = pcdVar.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        TLRPC.Message message = arrayList3.get(i5);
                        i5++;
                        mu6 mu6Var2 = new mu6();
                        xa7 xa7Var2 = new xa7(i, message, false, true);
                        mu6Var2.e = xa7Var2;
                        TLRPC.Document I02 = xa7Var2.I0();
                        if (I02 != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= I02.attributes.size()) {
                                    tL_documentAttributeAudio2 = null;
                                } else if (I02.attributes.get(i6) instanceof TLRPC.TL_documentAttributeAudio) {
                                    tL_documentAttributeAudio2 = (TLRPC.TL_documentAttributeAudio) I02.attributes.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (tL_documentAttributeAudio2 != null) {
                                mu6Var2.a = tL_documentAttributeAudio2.performer;
                                mu6Var2.b = tL_documentAttributeAudio2.title;
                                mu6Var2.c = (int) tL_documentAttributeAudio2.duration;
                                arrayList2.add(mu6Var2);
                            }
                        }
                    }
                    int i7 = pcdVar.next_rate;
                    f32Var.q0 = i7;
                    if (i7 != 0 || (pcdVar.count > 0 && arrayList2.size() < pcdVar.count)) {
                        z = true;
                    }
                    f32Var.r0 = z;
                    f32Var.h0();
                    break;
                }
                break;
        }
    }
}
