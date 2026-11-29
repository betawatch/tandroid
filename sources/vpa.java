// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnFailureListener;
import java.io.FileNotFoundException;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class vpa implements lfc, fe, xrb, yrb, pna, OnFailureListener, tfc, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void c(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void d(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    @Override // yrb
    public final void a(int i, View view) {
        ((d0b) view).setColor(i);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 15:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.TL_username.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TL_bots.BotInfo.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.TL_messageRange.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.TL_channelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.Chat.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.TL_sendAsPeer.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_sponsoredMessageReportOption.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.ChatParticipant.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // xrb
    public final int f(View view) {
        return ((d0b) view).y;
    }

    @Override // pna
    public final float g(RecyclerView recyclerView) {
        return rna.j(recyclerView);
    }

    @Override // lfc
    public final Object i(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 0:
                if (num.intValue() != 0) {
                    break;
                } else {
                    break;
                }
            default:
                if (num.intValue() != 0) {
                    break;
                } else if (num2.intValue() != 0) {
                    break;
                } else {
                    break;
                }
        }
        return String.valueOf(num2);
    }

    @Override // pna
    public final RecyclerView k(View view) {
        return ((e2b) view).a;
    }

    @Override // pna
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        mk9.d(recyclerView);
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 2:
                sxa.h2(new rac(6, null));
                break;
            default:
                ieVar.dismiss();
                break;
        }
    }

    public /* synthetic */ vpa(byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }
}
