            package com.google.protobuf;

            import com.google.protobuf.GeneratedMessage;
            import com.google.protobuf.GeneratedMessage.Builder;
            import com.google.protobuf.MessageOrBuilder;
            
            /* JADX INFO: loaded from: classes.dex */
            public class SingleFieldBuilder<MType extends GeneratedMessage, BType extends GeneratedMessage.Builder, IType extends MessageOrBuilder> implements AbstractMessage.BuilderParent {
                private BType builder;
                private boolean isClean;
                private MType message;
                private AbstractMessage.BuilderParent parent;

                public SingleFieldBuilder(MType mtype, AbstractMessage.BuilderParent builderParent, boolean z) {
                    this.message = (MType) Internal.checkNotNull(mtype);
                    this.parent = builderParent;
                    this.isClean = z;
                }

                private void onChanged() {
                    AbstractMessage.BuilderParent builderParent;
                    if (this.builder != null) {
                        this.message = null;
                    }
                    if (!this.isClean || (builderParent = this.parent) == null) {
                        return;
                    }
                    builderParent.markDirty();
                    this.isClean = false;
                }

                public MType build() {
                    this.isClean = true;
                    return (MType) getMessage();
                }

                public SingleFieldBuilder<MType, BType, IType> clear() {
                    MType mtype = this.message;
                    this.message = (MType) (mtype != null ? mtype.getDefaultInstanceForType() : this.builder.getDefaultInstanceForType());
                    BType btype = this.builder;
                    if (btype != null) {
                        btype.dispose();
                        this.builder = null;
                    }
                    onChanged();
                    this.isClean = true;
                    return this;
                }

                public void dispose() {
                    this.parent = null;
                }

                public BType getBuilder() {
                    BType btype = this.builder;
                    if (btype != null) {
                        return btype;
                    }
                    BType btype2 = (BType) this.message.newBuilderForType(this);
                    this.builder = btype2;
                    btype2.mergeFrom(this.message);
                    btype2.markClean();
                    return btype2;
                }

                public MType getMessage() {
                    if (this.message == null) {
                        this.message = (MType) this.builder.buildPartial();
                    }
                    return this.message;
                }

                public IType getMessageOrBuilder() {
                    BType btype = this.builder;
                    return btype != null ? btype : this.message;
                }

                @Override // com.google.protobuf.AbstractMessage.BuilderParent
                public void markDirty() {
                    onChanged();
                }

                /* JADX WARN: Code duplicated, block: B:7:0x000f  */
                public SingleFieldBuilder<MType, BType, IType> mergeFrom(MType mtype) {
                    if (this.builder == null) {
                        Message message = this.message;
                        if (message == message.getDefaultInstanceForType()) {
                            this.message = mtype;
                        } else {
                            getBuilder().mergeFrom((Message) mtype);
                        }
                    } else {
                        getBuilder().mergeFrom((Message) mtype);
                    }
                    onChanged();
                    return this;
                }

                public SingleFieldBuilder<MType, BType, IType> setMessage(MType mtype) {
                    this.message = (MType) Internal.checkNotNull(mtype);
                    BType btype = this.builder;
                    if (btype != null) {
                        btype.dispose();
                        this.builder = null;
                    }
                    onChanged();
                    return this;
                }
            }
