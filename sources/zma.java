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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class zma implements vd, alc, ixb, jxb, ata, OnFailureListener, ilc, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ ShortcutManager a(Object obj) {
        return (ShortcutManager) obj;
    }

    public static /* bridge */ /* synthetic */ Class d() {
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

    @Override // jxb
    public final void c(int i, View view) {
        ((r5b) view).setColor(i);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 23:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.TL_username.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // ixb
    public final int e(View view) {
        return ((r5b) view).y;
    }

    @Override // ata
    public final float f(RecyclerView recyclerView) {
        return cta.j(recyclerView);
    }

    @Override // alc
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 8:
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

    @Override // ata
    public final RecyclerView h(View view) {
        return ((v7b) view).a;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                deVar.dismiss();
                break;
            case 2:
                deVar.dismiss();
                break;
            case 3:
                deVar.dismiss();
                break;
            case 10:
                h3b.b2(new fgc(6, null));
                break;
            default:
                deVar.dismiss();
                break;
        }
    }

    @Override // ata
    public final /* synthetic */ void q(RecyclerView recyclerView) {
        op9.d(recyclerView);
    }

    public /* synthetic */ zma(byte b) {
        this.a = b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
    }

    private final void l(de deVar, int i) {
    }
}
