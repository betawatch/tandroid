// default package

import android.content.pm.ShortcutManager;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnFailureListener;
import java.io.FileNotFoundException;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class vka implements ed, mhc, xtb, ytb, upa, OnFailureListener, uhc, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ ShortcutManager b(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class h() {
        return ShortcutManager.class;
    }

    public static /* synthetic */ void i(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void k(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // ytb
    public final void a(int i, View view) {
        ((h2b) view).setColor(i);
    }

    @Override // upa
    public final float d(RecyclerView recyclerView) {
        return wpa.j(recyclerView);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 20:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.TL_username.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_bots.BotInfo.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_messageRange.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.TL_channelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // xtb
    public final int e(View view) {
        return ((h2b) view).y;
    }

    @Override // upa
    public final RecyclerView f(View view) {
        return ((i4b) view).a;
    }

    @Override // mhc
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 5:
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

    @Override // upa
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        mm9.d(recyclerView);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 0:
                hdVar.dismiss();
                break;
            case 7:
                wza.b2(new scc(6, null));
                break;
            default:
                hdVar.dismiss();
                break;
        }
    }

    public /* synthetic */ vka(byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }
}
