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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class wka implements ed, phc, ztb, aub, vpa, OnFailureListener, xhc, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ ShortcutManager c(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class f() {
        return ShortcutManager.class;
    }

    public static /* synthetic */ void h(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void k(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override // aub
    public final void a(int i, View view) {
        ((i2b) view).setColor(i);
    }

    @Override // vpa
    public final float b(RecyclerView recyclerView) {
        return xpa.j(recyclerView);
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

    @Override // ztb
    public final int e(View view) {
        return ((i2b) view).y;
    }

    @Override // phc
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

    @Override // vpa
    public final RecyclerView i(View view) {
        return ((j4b) view).a;
    }

    @Override // vpa
    public final /* synthetic */ void p(RecyclerView recyclerView) {
        nm9.d(recyclerView);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 0:
                hdVar.dismiss();
                break;
            case 7:
                xza.b2(new ucc(6, null));
                break;
            default:
                hdVar.dismiss();
                break;
        }
    }

    public /* synthetic */ wka(byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }
}
