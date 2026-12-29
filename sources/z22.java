// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class z22 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g32 b;
    public final /* synthetic */ mk7 c;
    public final /* synthetic */ int d;

    public /* synthetic */ z22(g32 g32Var, mk7 mk7Var, int i, byte b) {
        this.a = b;
        this.b = g32Var;
        this.c = mk7Var;
        this.d = i;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2;
        byte b = this.a;
        boolean z = false;
        int i = this.d;
        mk7 mk7Var = this.c;
        g32 g32Var = this.b;
        switch (b) {
            case 0:
                edd eddVar = (edd) obj;
                g32Var.s0 = -1;
                g32Var.B0 = false;
                if (eddVar != null) {
                    mk7Var.o4(eddVar.users, false);
                    ArrayList<ntb> arrayList = eddVar.results;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        ntb ntbVar = arrayList.get(i2);
                        i2++;
                        ntb ntbVar2 = ntbVar;
                        if (ntbVar2 instanceof otb) {
                            otb otbVar = (otb) ntbVar2;
                            if (otbVar.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i3 = g32Var.A0;
                                g32Var.A0 = i3 - 1;
                                tL_message.id = i3;
                                tL_message.peer_id = new llc();
                                llc llcVar = new llc();
                                tL_message.from_id = llcVar;
                                ukc ukcVar = tL_message.peer_id;
                                long e = t9f.h(i).e();
                                llcVar.user_id = e;
                                ukcVar.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = otbVar.document;
                                tL_message.flags |= 768;
                                sv6 sv6Var = new sv6();
                                dc7 dc7Var = new dc7(i, tL_message, false, true);
                                sv6Var.e = dc7Var;
                                TLRPC.Document I0 = dc7Var.I0();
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
                                        sv6Var.a = tL_documentAttributeAudio.performer;
                                        sv6Var.b = tL_documentAttributeAudio.title;
                                        sv6Var.c = (int) tL_documentAttributeAudio.duration;
                                        g32Var.e0.add(sv6Var);
                                    }
                                }
                            }
                        }
                    }
                    g32Var.z0 = eddVar.next_offset;
                    g32Var.v0 = !TextUtils.isEmpty(r13);
                    g32Var.h0();
                    break;
                }
                break;
            default:
                ifd ifdVar = (ifd) obj;
                ArrayList arrayList2 = g32Var.d0;
                g32Var.m0 = -1;
                g32Var.o0 = false;
                if (ifdVar != null) {
                    mk7Var.o4(ifdVar.users, false);
                    mk7Var.h4(ifdVar.chats, false);
                    ArrayList<TLRPC.Message> arrayList3 = ifdVar.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        TLRPC.Message message = arrayList3.get(i5);
                        i5++;
                        sv6 sv6Var2 = new sv6();
                        dc7 dc7Var2 = new dc7(i, message, false, true);
                        sv6Var2.e = dc7Var2;
                        TLRPC.Document I02 = dc7Var2.I0();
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
                                sv6Var2.a = tL_documentAttributeAudio2.performer;
                                sv6Var2.b = tL_documentAttributeAudio2.title;
                                sv6Var2.c = (int) tL_documentAttributeAudio2.duration;
                                arrayList2.add(sv6Var2);
                            }
                        }
                    }
                    int i7 = ifdVar.next_rate;
                    g32Var.q0 = i7;
                    if (i7 != 0 || (ifdVar.count > 0 && arrayList2.size() < ifdVar.count)) {
                        z = true;
                    }
                    g32Var.r0 = z;
                    g32Var.h0();
                    break;
                }
                break;
        }
    }
}
