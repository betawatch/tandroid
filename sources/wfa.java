// default package

import android.util.SparseArray;
import java.math.BigInteger;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_acceptEncryption;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class wfa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bga b;
    public final /* synthetic */ TLRPC.EncryptedChat c;

    public /* synthetic */ wfa(bga bgaVar, TLRPC.EncryptedChat encryptedChat, byte b) {
        this.a = b;
        this.b = bgaVar;
        this.c = encryptedChat;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte[] bArr;
        byte b = this.a;
        TLRPC.EncryptedChat encryptedChat = this.c;
        bga bgaVar = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                SparseArray sparseArray = bgaVar.e;
                if (tL_error != null) {
                    sparseArray.remove(encryptedChat.id);
                    break;
                } else {
                    TLRPC.messages_DhConfig messages_dhconfig = (TLRPC.messages_DhConfig) tLObject;
                    if (tLObject instanceof TLRPC.TL_messages_dhConfig) {
                        byte[] bArr2 = messages_dhconfig.p;
                        int i = messages_dhconfig.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr2, i)) {
                            sparseArray.remove(encryptedChat.id);
                            bgaVar.f(encryptedChat.id, false);
                            break;
                        } else {
                            et7 messagesStorage = bgaVar.getMessagesStorage();
                            byte[] bArr3 = messages_dhconfig.p;
                            messagesStorage.I();
                            messagesStorage.y = bArr3;
                            et7 messagesStorage2 = bgaVar.getMessagesStorage();
                            int i2 = messages_dhconfig.g;
                            messagesStorage2.I();
                            messagesStorage2.H = i2;
                            et7 messagesStorage3 = bgaVar.getMessagesStorage();
                            int i3 = messages_dhconfig.version;
                            messagesStorage3.I();
                            messagesStorage3.x = i3;
                            et7 messagesStorage4 = bgaVar.getMessagesStorage();
                            et7 messagesStorage5 = bgaVar.getMessagesStorage();
                            messagesStorage5.I();
                            int i4 = messagesStorage5.x;
                            et7 messagesStorage6 = bgaVar.getMessagesStorage();
                            messagesStorage6.I();
                            int i5 = messagesStorage6.H;
                            et7 messagesStorage7 = bgaVar.getMessagesStorage();
                            messagesStorage7.I();
                            messagesStorage4.a.b(new at1((Object) messagesStorage4, i4, i5, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr4 = new byte[256];
                    for (int i6 = 0; i6 < 256; i6++) {
                        bArr4[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ messages_dhconfig.random[i6]);
                    }
                    encryptedChat.a_or_b = bArr4;
                    encryptedChat.seq_in = -1;
                    encryptedChat.seq_out = 0;
                    et7 messagesStorage8 = bgaVar.getMessagesStorage();
                    messagesStorage8.I();
                    BigInteger bigInteger = new BigInteger(1, messagesStorage8.y);
                    bgaVar.getMessagesStorage().I();
                    BigInteger modPow = BigInteger.valueOf(r5.H).modPow(new BigInteger(1, bArr4), bigInteger);
                    BigInteger bigInteger2 = new BigInteger(1, encryptedChat.g_a);
                    if (!Utilities.w(bigInteger2, bigInteger)) {
                        sparseArray.remove(encryptedChat.id);
                        bgaVar.f(encryptedChat.id, false);
                        break;
                    } else {
                        byte[] byteArray = modPow.toByteArray();
                        if (byteArray.length > 256) {
                            byte[] bArr5 = new byte[256];
                            System.arraycopy(byteArray, 1, bArr5, 0, 256);
                            byteArray = bArr5;
                        }
                        byte[] byteArray2 = bigInteger2.modPow(new BigInteger(1, bArr4), bigInteger).toByteArray();
                        if (byteArray2.length <= 256) {
                            if (byteArray2.length < 256) {
                                bArr = new byte[256];
                                System.arraycopy(byteArray2, 0, bArr, 256 - byteArray2.length, byteArray2.length);
                                for (int i7 = 0; i7 < 256 - byteArray2.length; i7++) {
                                    bArr[i7] = 0;
                                }
                            }
                            byte[] n = Utilities.n(byteArray2);
                            byte[] bArr6 = new byte[8];
                            System.arraycopy(n, n.length - 8, bArr6, 0, 8);
                            encryptedChat.auth_key = byteArray2;
                            encryptedChat.key_create_date = bgaVar.getConnectionsManager().getCurrentTime();
                            TLMethod_messages_acceptEncryption tLMethod_messages_acceptEncryption = new TLMethod_messages_acceptEncryption();
                            tLMethod_messages_acceptEncryption.g_b = byteArray;
                            TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat = new TLRPC.TL_inputEncryptedChat();
                            tLMethod_messages_acceptEncryption.peer = tL_inputEncryptedChat;
                            tL_inputEncryptedChat.chat_id = encryptedChat.id;
                            tL_inputEncryptedChat.access_hash = encryptedChat.access_hash;
                            tLMethod_messages_acceptEncryption.key_fingerprint = Utilities.g(bArr6);
                            bgaVar.getConnectionsManager().sendRequest(tLMethod_messages_acceptEncryption, new wfa(bgaVar, encryptedChat, b2), 64);
                            break;
                        } else {
                            bArr = new byte[256];
                            System.arraycopy(byteArray2, byteArray2.length - 256, bArr, 0, 256);
                        }
                        byteArray2 = bArr;
                        byte[] n2 = Utilities.n(byteArray2);
                        byte[] bArr62 = new byte[8];
                        System.arraycopy(n2, n2.length - 8, bArr62, 0, 8);
                        encryptedChat.auth_key = byteArray2;
                        encryptedChat.key_create_date = bgaVar.getConnectionsManager().getCurrentTime();
                        TLMethod_messages_acceptEncryption tLMethod_messages_acceptEncryption2 = new TLMethod_messages_acceptEncryption();
                        tLMethod_messages_acceptEncryption2.g_b = byteArray;
                        TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat2 = new TLRPC.TL_inputEncryptedChat();
                        tLMethod_messages_acceptEncryption2.peer = tL_inputEncryptedChat2;
                        tL_inputEncryptedChat2.chat_id = encryptedChat.id;
                        tL_inputEncryptedChat2.access_hash = encryptedChat.access_hash;
                        tLMethod_messages_acceptEncryption2.key_fingerprint = Utilities.g(bArr62);
                        bgaVar.getConnectionsManager().sendRequest(tLMethod_messages_acceptEncryption2, new wfa(bgaVar, encryptedChat, b2), 64);
                    }
                }
            default:
                bgaVar.e.remove(encryptedChat.id);
                if (tL_error == null) {
                    TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) tLObject;
                    encryptedChat2.auth_key = encryptedChat.auth_key;
                    encryptedChat2.user_id = encryptedChat.user_id;
                    encryptedChat2.seq_in = encryptedChat.seq_in;
                    encryptedChat2.seq_out = encryptedChat.seq_out;
                    encryptedChat2.key_create_date = encryptedChat.key_create_date;
                    encryptedChat2.key_use_count_in = encryptedChat.key_use_count_in;
                    encryptedChat2.key_use_count_out = encryptedChat.key_use_count_out;
                    bgaVar.getMessagesStorage().a2(encryptedChat2);
                    bgaVar.getMessagesController().k4(encryptedChat2, false);
                    cn.g3(new ufa(bgaVar, encryptedChat2, (byte) 1));
                    break;
                }
                break;
        }
    }
}
